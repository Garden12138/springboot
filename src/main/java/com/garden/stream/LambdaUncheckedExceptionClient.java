package com.garden.stream;

import java.util.Arrays;
import java.util.List;

/**
 * lambda非检查异常处理客户端
 * Created by Garden on 2020-11-17 16:09
 */
public class LambdaUncheckedExceptionClient {

    public static void main(String[] args) {
        //编译可通过，运行时可能出现异常（当i为0时，将抛出ArithmeticException）
        List<Integer> list = Arrays.asList(0,1,2,3,4,5);
        list.forEach(i -> System.out.println(1 / i));

        //处理ArithmeticException
        //1.直接在lambda内捕获异常并处理
        list.forEach(i -> {
            try {
                System.out.println(1 / i);
            }catch (ArithmeticException ae) {
                System.err.println("ArithmeticException occured：" + ae.getMessage());
            }
        });
        //2.使用自定义异常封装类
        list.forEach(LambdaUncheckedExceptionWrapper.consumerWrapperWithExceptionClass(
                i -> System.out.println(1 / i),ArithmeticException.class));
    }

}
