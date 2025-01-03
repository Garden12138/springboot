package com.garden;

import com.zx.sms.BaseMessage;
import com.zx.sms.LongSMSMessage;
import com.zx.sms.codec.cmpp.msg.CmppReportRequestMessage;
import com.zx.sms.common.util.ChannelUtil;
import com.zx.sms.connect.manager.EndpointConnector;
import com.zx.sms.connect.manager.EventLoopGroupFactory;
import com.zx.sms.connect.manager.ExitUnlimitCirclePolicy;
import com.zx.sms.handler.api.AbstractBusinessHandler;
import com.zx.sms.session.cmpp.SessionState;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.concurrent.Promise;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/**
 * @author Garden
 * @date: 2024/12/31 11:49
 */
public abstract class MessageReceiveHandler extends AbstractBusinessHandler {
    protected static final Logger logger = LoggerFactory.getLogger(MessageReceiveHandler.class);
    private int rate = 1;

    private long lastNum = 0;
    private Map<String, AtomicLong> initedMap = new ConcurrentHashMap<String,AtomicLong>();

    private final Object lock = new Object();

    public AtomicLong getCnt() {
        AtomicLong count = initedMap.get(getEndpointEntity().getId());
        return count;
    }

    @Override
    public String name() {
        return "MessageReceiveHandler-smsBiz";
    }

    @Override
    public synchronized void userEventTriggered(final ChannelHandlerContext ctx, Object evt) throws Exception {
        synchronized (lock) {
            AtomicLong count = initedMap.get(getEndpointEntity().getId());

            if (evt == SessionState.Connect && count == null) {
                initedMap.put(getEndpointEntity().getId(), new AtomicLong());

                EventLoopGroupFactory.INS.submitUnlimitCircleTask(new Callable<Boolean>() {

                    @Override
                    public Boolean call() throws Exception {
                        AtomicLong cnt = initedMap.get(getEndpointEntity().getId());

                        long nowcnt = cnt.get();
                        EndpointConnector conn = getEndpointEntity().getSingletonConnector();

                        logger.info("{} channels : {},Totle Receive Msg Num:{},   speed : {}/s",getEndpointEntity().getId(),
                                conn == null ? 0 : conn.getConnectionNum(), nowcnt, (nowcnt - lastNum) / rate);
                        lastNum = nowcnt;
                        // TODO 服务端发送能力
                        Promise<BaseMessage> frefuture = null;
                        AtomicInteger totleCnt = new AtomicInteger(1);
                        final AtomicInteger tmptotal = totleCnt;
                        while (nowcnt > 0 && tmptotal.get() > 0) {
                            List<Promise<BaseMessage>> futures = null;
                            ChannelFuture chfuture = null;
                            // TODO 发送处，可能需要从消息队列获取需发送的短信信息
                            CmppReportRequestMessage msg = new CmppReportRequestMessage();
                            msg.setStat("send report to client...");
                            msg.setDestterminalId("send report to client....");
                            //测试专用，每个发送方法调一次
                            int mod = tmptotal.get()  % 3;
                            if(mod == 0) {
                                chfuture = ChannelUtil.asyncWriteToEntity(getEndpointEntity().getId(), msg);
                            }else if(mod ==1) {
                                futures = ChannelUtil.syncWriteLongMsgToEntity(getEndpointEntity().getId(), (BaseMessage) msg);
                            }else {
                                chfuture = ctx.writeAndFlush(msg);
                            }

                            if (chfuture != null) {
                                chfuture.addListener(new GenericFutureListener<ChannelFuture>() {
                                    @Override
                                    public void operationComplete(ChannelFuture future) throws Exception {
                                        if (future.isSuccess()) {
//										 logger.info("response:{}",future.get());
                                        } else {
//										 logger.error("response:{}",future.cause());
                                        }
                                    }
                                });
                                chfuture.sync();
                            }

                            nowcnt--;
                            tmptotal.decrementAndGet();
                            if (futures != null) {
                                try {
                                    for (Promise<BaseMessage> future : futures) {
                                        future.addListener(new GenericFutureListener<Future<BaseMessage>>() {
                                            @Override
                                            public void operationComplete(Future<BaseMessage> future) throws Exception {
                                                if (future.isSuccess()) {
//												 logger.info("response:{}",future.get());
                                                } else {
//												 logger.error("response:{}",future.cause());
                                                }
                                            }
                                        });
                                        frefuture = future;
                                    }

                                } catch (Exception e) {
                                    e.printStackTrace();
                                    nowcnt--;
                                    tmptotal.decrementAndGet();
                                    break;
                                }
                            }else if(chfuture==null) {
                                //连接不可写了，等待上一个response回来
                                //再把消息发出去
                                ctx.writeAndFlush(msg);

                                if(frefuture!=null) {
                                    frefuture.sync();
                                    frefuture = null;
                                }else {
                                    break;
                                }
                            }
                        }
                        return true;
                    }
                }, new ExitUnlimitCirclePolicy() {
                    @Override
                    public boolean notOver(Future future) {
                        boolean inited = getEndpointEntity().getSingletonConnector().getConnectionNum() > 0;
                        return inited;
                    }
                }, rate * 1000);
            }
        }
        ctx.fireUserEventTriggered(evt);
    }

    protected abstract ChannelFuture reponse(final ChannelHandlerContext ctx, Object msg);

    @Override
    public void channelRead(final ChannelHandlerContext ctx, final Object msg) throws Exception {
        // TODO 接收处
        logger.info("receive: {}", msg.toString());
        if(msg instanceof LongSMSMessage) {
            logger.debug("receive : {}",((LongSMSMessage)msg).getUniqueLongMsgId());
            if(((LongSMSMessage) msg).getFragments()!=null) {
                for(LongSMSMessage f :(List<LongSMSMessage>) ((LongSMSMessage) msg).getFragments()) {
                    logger.debug("receive : {}",((LongSMSMessage)f).getUniqueLongMsgId());
                }
            }
        }

        ChannelFuture future = reponse(ctx, msg);
        if (future != null && msg instanceof BaseMessage)

            future.addListener(new GenericFutureListener() {
                @Override
                public void operationComplete(Future future) throws Exception {
                    if(msg instanceof LongSMSMessage) {
                        AtomicLong cnt = initedMap.get(getEndpointEntity().getId());
                        cnt.incrementAndGet();
                    }

                }
            });
    }

    public MessageReceiveHandler clone() throws CloneNotSupportedException {
        MessageReceiveHandler ret = (MessageReceiveHandler) super.clone();
        return ret;
    }

}
