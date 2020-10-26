package com.garden.stream;

import java.util.Arrays;
import java.util.Collection;
import java.util.function.Predicate;

/**
 * Stream基础操作类
 * Created by Garden on 2020-10-26 21:20
 */
public class StreamBaseOp<T> {


    /**
     * 判断集合内是否任意元素符合断言条件
     * @param collection
     * @param predicate
     * @param <T>
     * @return
     */
    public static<T> boolean anyMatch(Collection<T> collection, Predicate<? super T> predicate) {
        return collection.stream().anyMatch(predicate);
    }

    /**
     * 判断集合内是否全部元素符合断言条件
     * @param collection
     * @param predicate
     * @param <T>
     * @return
     */
    public static<T> boolean allMatch(Collection<T> collection, Predicate<? super T> predicate) {
        return collection.stream().allMatch(predicate);
    }

    /**
     * 判断集合内是否没有元素符合断言条件
     * @param collection
     * @param predicate
     * @param <T>
     * @return
     */
    public static<T> boolean noneMatch(Collection<T> collection, Predicate<? super T> predicate) {
        return collection.stream().noneMatch(predicate);
    }

    public static void main(String[] args) {
        System.err.println(">>> Matching...");
        boolean anyMatch = StreamBaseOp.anyMatch(Arrays.asList("s2", "s3"),element -> element.contains("s1"));
        boolean allMatch = StreamBaseOp.allMatch(Arrays.asList("s1", "s1"),element -> element.contains("s1"));
        boolean noneMatch = StreamBaseOp.noneMatch(Arrays.asList("s1", "s3"),element -> element.contains("s1"));
        System.err.println(">>> Result..." +
                " anyMatch:" + anyMatch + " allMatch:" + allMatch + " noneMatch:" + noneMatch);
    }

}
