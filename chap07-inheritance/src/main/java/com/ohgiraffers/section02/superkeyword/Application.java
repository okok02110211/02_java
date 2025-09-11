package com.ohgiraffers.section02.superkeyword;

import java.util.Date;

public class Application {
    public static void main(String[] args) {
        Product product1 = new Product();
        System.out.println(product1.getInformation());

        Product product2 = new Product(
                "s-1234", "삼성", "갤럭시폴드", 1800000, new Date()
        );
        System.out.println(product2.getInformation());

        Computer computer1 = new Computer();
        System.out.println(computer1.getInformation());

        Computer computer2 = new Computer(
                "퀼컴 스냅드래곤", 512, 16, "안드로이드"
        );
        System.out.println(computer2.getInformation());

        Computer computer3 = new Computer(
                "s-1234", "삼성", "갤럭시폴드", 1800000, new Date(),
                "퀼컴 스냅드래곤", 512, 16, "안드로이드"
        );
        System.out.println(computer3.getInformation());


    }
}
