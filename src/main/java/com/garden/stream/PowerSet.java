package com.garden.stream;

import java.util.*;

/**
 * @author Garden
 * @date: 2022/3/2 5:16 下午
 */
public class PowerSet {

    public static final <E> Collection<Set<E>> of(Set<E> s) {

        List<E> src = new ArrayList<>(s);

        if (src.size() > 30) throw new IllegalArgumentException("Set too big " + s);

        return new AbstractList<Set<E>>() {
            @Override
            public int size() {
                return 1 << src.size();
            }

            @Override
            public boolean contains(Object o) {
                return o instanceof Set && src.containsAll((Set)o);
            }

            @Override
            public Set<E> get(int index) {
                Set<E> result = new HashSet<>();
                for (int i = 0; index != 0; i++, index >>= 1) {
                    if ((index & 1) == 1) {
                        result.add(src.get(i));
                    }
                }
                return result;
            }
        };
    }

    public static void main(String[] args) {
        Set<String> hs = new HashSet<>();
        hs.add("a");
        hs.add("b");
        hs.add("c");
        Collection<Set<String>> sub = PowerSet.of(hs);
        sub.forEach(System.out::println);
        System.out.println("-----------");
        System.out.println(((List<Set<String>>)sub).get(7));
    }

}
