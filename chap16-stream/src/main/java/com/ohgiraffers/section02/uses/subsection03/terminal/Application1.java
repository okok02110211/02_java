package com.ohgiraffers.section02.uses.subsection03.terminal;

import java.util.stream.IntStream;

public class Application1 {
    public static void main(String[] args) {
        /* 스트림의 최종 연산 중 하나인 calculating 에 대해 이해하고 사용할 수 있다. */
        long count = IntStream.range(1, 10).count();
        long sum = IntStream.range(1, 10).sum();
        System.out.println("count : " + count);
        System.out.println("sum : " + sum);

        /* */
    }
}
