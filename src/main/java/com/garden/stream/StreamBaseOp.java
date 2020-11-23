package com.garden.stream;

import java.util.*;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collector;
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

    /**
     * 先将层级关系铺平,再加工Stream中的值，最后将加工后的值以新的Stream返回
     * @param collection
     * @param mapper
     * @param <T>
     * @return
     */
    public static<T> Stream flatMap(Collection<T> collection, Function mapper) {
        return collection.stream().flatMap(mapper);
    }

    /**
     * 将集合数据以指定值为起始值进行累计数值运算
     * @param collection
     * @param identity
     * @param accumulator
     * @param <T>
     * @return
     */
    public static<T> T reduce(Collection<T> collection,T identity, BinaryOperator<T> accumulator) {
        return collection.stream().reduce(identity,accumulator);
    }

    /**
     * 将集合数据流转换为指定集合类型
     * @param stream
     * @param collector
     * @param <T>
     * @return
     */
    public static<T> Collection<T> collect(Stream<T> stream, Collector collector) {
        return (Collection<T>) stream.collect(collector);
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

        System.err.println(">>> FlatMap...");
        BookCase bookCaseA = new BookCase("bookCaseA");
        List<String> bookCaseABooks = new ArrayList<>();
        bookCaseABooks.add("book-1");
        bookCaseABooks.add("book-2");
        bookCaseA.setBooks(bookCaseABooks);
        BookCase bookCaseB = new BookCase("bookCaseB");
        List<String> bookCaseBBooks = new ArrayList<>();
        bookCaseBBooks.add("book-3");
        bookCaseBBooks.add("book-4");
        bookCaseB.setBooks(bookCaseBBooks);
        List<BookCase> bookCases = new ArrayList<>();
        bookCases.add(bookCaseA);
        bookCases.add(bookCaseB);
        Stream<String> flatMap = StreamBaseOp.flatMap(bookCases,object -> {
            BookCase bookCase = (BookCase) object;
            List<String> newBooks = new ArrayList<>();
            for (String book : bookCase.getBooks()) {
                book += " new!";
                newBooks.add(book);
            }
            bookCase.setBooks(newBooks);
            return bookCase.getBooks().stream();
        });
        System.err.println(">>> Result..." + " flatMap:" + flatMap.collect(Collectors.toList()));

        System.err.println(">>> Reduction...");
        Integer reduce = StreamBaseOp.reduce(Arrays.asList(1,2,3),0, (a,b) -> a + b);
        System.err.println(">>> Result..." + " reduce:" + reduce);

        System.err.println(">>> Collecting...");
        Set<Integer> collect = (Set<Integer>) StreamBaseOp.collect(Arrays.asList(1, 2).stream(),Collectors.toSet());
        System.err.println(">>> Result..." + " collect:" + collect);

        Stream<Integer> stream = Stream.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        stream.filter(i -> i <= 5).forEach(i -> System.err.print(i + " "));
        System.err.println();
        CustomerStream.of(stream,i -> i <= 5).forEach(i -> System.err.print(i + " "));
        System.err.println();
        CustomerForEach.forEach(stream, (i, breaker) -> {
            if (i > 5 ) {
                breaker.stop();
            } else {
                System.err.print(i + " ");
            }
        });
        System.err.println();
    }

}
