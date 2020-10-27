package com.garden.stream;

import java.util.Arrays;
import java.util.Collection;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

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

    /**
     * 根据断言条件过滤集合数据流
     * @param collection
     * @param predicate
     * @param <T>
     * @return
     */
    public static<T> Stream<T> filter(Collection<T> collection, Predicate<? super T> predicate) {
        return collection.stream().filter(predicate);
    }

    /**
     * 加工Stream中的值，将加工后的值以新的Stream返回
     * @param collection
     * @param mapper
     * @param <T>
     * @return
     */
    public static<T> Stream map(Collection<T> collection, Function mapper) {
        return collection.stream().map(mapper);
    }

    public static void main(String[] args) {
        System.err.println(">>> Matching...");
        boolean anyMatch = StreamBaseOp.anyMatch(Arrays.asList("s2", "s3"),element -> element.contains("s1"));
        boolean allMatch = StreamBaseOp.allMatch(Arrays.asList("s1", "s1"),element -> element.contains("s1"));
        boolean noneMatch = StreamBaseOp.noneMatch(Arrays.asList("s1", "s3"),element -> element.contains("s1"));
        System.err.println(">>> Result..." +
                " anyMatch:" + anyMatch + " allMatch:" + allMatch + " noneMatch:" + noneMatch);

        System.err.println(">>> Filtering...");
        Stream<String> filter = StreamBaseOp.filter(Arrays.asList("s1", "s2"),element -> element.contains("s1"));
        System.err.println(">>> Result..." + " filter:" + filter.collect(Collectors.toList()));

        System.err.println(">>> Mapping...");
        Stream<String> map = StreamBaseOp.map(Arrays.asList("s1", "s2"),element -> {return element + "-map";});
        System.err.println(">>> Result..." + " map:" + map.collect(Collectors.toList()));

    }

}
