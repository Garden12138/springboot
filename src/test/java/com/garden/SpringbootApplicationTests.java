package com.garden;

import com.zx.sms.common.GlobalConstance;
import com.zx.sms.connect.manager.EndpointEntity;
import com.zx.sms.connect.manager.EndpointManager;
import com.zx.sms.connect.manager.cmpp.CMPPClientEndpointEntity;
import com.zx.sms.connect.manager.cmpp.CMPPServerChildEndpointEntity;
import com.zx.sms.connect.manager.cmpp.CMPPServerEndpointEntity;
import com.zx.sms.handler.api.AbstractBusinessHandler;
import com.zx.sms.handler.api.BusinessHandlerInterface;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.ResourceLeakDetector;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.LockSupport;

@RunWith(SpringRunner.class)
@SpringBootTest
public class SpringbootApplicationTests {

    @Test
    public void contextLoads() {
    }

    private static final Logger logger = LoggerFactory.getLogger(SpringbootApplicationTests.class);

    /**
     * client --> server
     * 理论上是支持server --> client 链路的report传输，关键点应该还是在handler，需要研究一下：
     *   CMPPMessageReceiveHandler参考CMPPResponseSenderHandler
     *   CMPPSessionConnectedHandler需要重写@Override channelRead()方法
     *
     * @throws Exception
     */
    @Test
    public void testCMPPEndpoint() throws Exception {
        ResourceLeakDetector.setLevel(ResourceLeakDetector.Level.ADVANCED);
        // 端口管理器，是单例模式，管理所有端口，并负责所有端口的打开，关闭，以及端口信息保存，以及连接断线重连
        final EndpointManager manager = EndpointManager.INS;

        //服务监听端口，包含一个List属性。 一个服务端口包含多个CMPPServerChildEndpointEntity端口
        CMPPServerEndpointEntity server = new CMPPServerEndpointEntity();
        server.setId("server");
        server.setHost("127.0.0.1");
        server.setPort(7890);
        server.setValid(true);
        server.setUseSSL(false); //使用ssl加密数据流
        //服务接收端口，包含CMPP连接用户名，密码，以及协议版本等信息
        CMPPServerChildEndpointEntity child = new CMPPServerChildEndpointEntity();
        child.setId("child");  //自定义通道账号ID，保持全局唯一
        child.setChartset(Charset.forName("utf-8"));
        child.setGroupName("test");   //自定义通道账号分组ID，用于对通道标识不同组，方便路由实现
        child.setUserName("901783");  //通道账号，可能和企业代码相同
        child.setPassword("ICP001");  //密码
        child.setValid(true);
        child.setVersion((short) 0x30);   //协议版本号，48是3.0 协议，32是2.0协议
        child.setMaxChannels((short) 4);
        child.setRetryWaitTimeSec((short) 30);
        child.setMaxRetryCnt((short) 3);
        child.setReSendFailMsg(true);
//		child.setWriteLimit(200);
//		child.setReadLimit(200);
        List<BusinessHandlerInterface> serverhandlers = new ArrayList<BusinessHandlerInterface>();
        serverhandlers.add(new CMPPMessageReceiveHandler()); //在这个handler里接收短信
        child.setBusinessHandlerSet(serverhandlers);
        server.addchild(child);

        manager.addEndpointEntity(server); // 将服务监听端口添加至端口管理器

        //客户端端口，包含CMPP连接用户名，密码，以及协议版本，以及服务端IP.port，用于连接服务端
        CMPPClientEndpointEntity client = new CMPPClientEndpointEntity();
        client.setId("client");   //自定义通道账号ID，保持全局唯一
//      client.setLocalhost("127.0.0.1");
//		client.setLocalport(65521);
        client.setHost("127.0.0.1"); //设置服务端IP
        client.setPort(7890); //设置服务端Port
        client.setChartset(Charset.forName("utf-8"));
        client.setGroupName("test"); //自定义通道账号分组ID，用于对通道标识不同组，方便路由实现
        client.setUserName("901783"); //通道账号，可能和企业代码相同
        client.setPassword("ICP001"); //密码
        client.setMsgSrc("902176");  //企业代码 ，可能和UserName相同
        client.setSpCode("10658762"); //服务代码，即显示到手机上的号码
        client.setMaxChannels((short) 10);  //最大连接数
        client.setVersion((short) 0x30);    //协议版本号
        client.setRetryWaitTimeSec((short) 30);//发送request后 等待N秒后没有收到response，则重发消息
        client.setMaxRetryCnt((short) 3);  // 发送消息的最大次数，如果为3，则表示连带第一次发送，再重试2次，一共发送3次
        client.setCloseWhenRetryFailed(false);  // 当发送消息次数达到最大（MaxRetryCnt）后 ，是否关闭连接。默认是 true 关闭连接
        client.setUseSSL(false);          //是否使用SSL加密连接，默认为false，不加密
        client.setWriteLimit(100);        //发送request消息的最大速度（单位条数）
        client.setReadLimit(100);         //接收request的最大速度（单位条数），当消息量超过一定限制后，消息将积压在TCP网络协议栈的接收缓冲区
        client.setWindow(16);         //设置发送消息的滑动窗口，滑动窗口默认为16，该大小根据网络时延不同，会影响发送速度
        client.setReSendFailMsg(false); //默认为false ,发送request是否保存在本地磁盘。如果为true，当进程关闭后，本地磁盘会保存未收到response的消息，当进程再次启动框架自动读取消息并发送。可能造成消息重复发送
        client.setSupportLongmsg(EndpointEntity.SupportLongMessage.BOTH);  //是否支持长短信的自动拆分和拼接
        List<BusinessHandlerInterface> clienthandlers = new ArrayList<BusinessHandlerInterface>();
        clienthandlers.add(new CMPPSessionConnectedHandler(1));  //在这个handler里发送短信，发送条数！！！
        client.setBusinessHandlerSet(clienthandlers);

        manager.addEndpointEntity(client); // 将客户端端口添加至端口管理器

        manager.openEndpoint(server); // 打开服务监听端口

        Thread.sleep(1000);
        for (int i = 0; i <= child.getMaxChannels() + 1; i++)
            manager.openEndpoint(client); // 根据服务端监听的最大通道数，打开客户端端口

        logger.info("server and client start.....");

//		Thread.sleep(300000);
        LockSupport.park();
        EndpointManager.INS.close();
    }

}
