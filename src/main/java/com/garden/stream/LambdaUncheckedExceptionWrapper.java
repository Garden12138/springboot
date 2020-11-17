package com.garden.stream;

import java.util.function.Consumer;

/**
 * lambda非检查异常处理封装类
 * Created by Garden on 2020-11-17 16:20
 */
public class LambdaUncheckedExceptionWrapper {

    /**
     * Consumer函数式接口参数的非检查异常处理封装方法
     * @param consumer Consumer函数式接口参数
     * @param clazz 异常类
     * @param <T> Consumer函数式接口参数类型
     * @param <E> 异常类类型
     * @return
     */
    public static <T, E extends Exception> Consumer<T> consumerWrapperWithExceptionClass(Consumer<T> consumer, Class<E> clazz) {
        return i -> {
            try {
                consumer.accept(i);
            } catch (Exception ex) {
                try {
                    E exCast = clazz.cast(ex);
                    System.err.println(clazz.getName() + " occured : " + exCast.getMessage());
                } catch (ClassCastException ccEx) {
                    throw ex;
                }
            }
        };
    }
}
