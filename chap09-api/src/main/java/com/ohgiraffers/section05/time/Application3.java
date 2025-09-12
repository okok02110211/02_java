package com.ohgiraffers.section05.time;

import java.time.LocalDateTime;

public class Application3 {
    public static void main(String[] args) {

        LocalDateTime localDateTime = LocalDateTime.now();
        LocalDateTime localDateTime1 = localDateTime.plusMinutes(30);
        LocalDateTime localDateTime2 = localDateTime.minusHours(3);
        LocalDateTime localDateTime3 = localDateTime.withDayOfYear(1);
        LocalDateTime localDateTime4 = localDateTime.plusDays(10);
        LocalDateTime localDateTime5 = localDateTime.minusYears(2);

        System.out.println("localDateTime = " + localDateTime);
        System.out.println("분 변경 = " + localDateTime1);
        System.out.println("시 변경 = " + localDateTime2);
        System.out.println("일 변경 = " + localDateTime3);
        System.out.println("일 변경 = " + localDateTime4);
        System.out.println("년 변경 = " + localDateTime5);

        /* time 패키지의 기능들은 "불변"의 특징을 가지므로 시간, 날짜를 변경할 경우
        * 새로운 인스턴스가 생성 되어 반환 된다. */
        System.out.println(localDateTime == localDateTime1);
        System.out.println(localDateTime1 == localDateTime2);

    }
}
