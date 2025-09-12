package com.ohgiraffers.section05.calendar;

import java.util.Date;

public class Application1 {
    public static void main(String[] args) {
        /* java.util.Date */

        /* 1. 기본 생성자 */
        Date today = new Date();
        System.out.println(today);

        /* 2. 매개변수 생성자 Date(long) */
        Date time = new Date(100000L);
        System.out.println(time);
    }
}
