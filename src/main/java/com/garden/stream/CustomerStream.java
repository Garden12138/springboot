package com.garden.stream;

import java.util.Spliterator;
import java.util.Spliterators;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

/**
 * 自定义Stream
 * Created by Garden on 2020-11-23 21:38
 */
public class CustomerStream{

    public static <T> Stream<T> of(Stream<T> stream, Predicate<T> predicate) {
        CustomerSpliterator<T> customerSpliterator = new CustomerSpliterator<>
                (stream.spliterator(), predicate);
        return StreamSupport.stream(customerSpliterator, false);
    }

}


