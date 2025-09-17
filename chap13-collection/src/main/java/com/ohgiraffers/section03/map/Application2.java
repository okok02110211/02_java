package com.ohgiraffers.section03.map;

import java.util.Properties;

public class Application2 {
    public static void main(String[] args) {
        /* Properties : 설정 파일의 값을 읽어서 어플리케이션에 적용할 때 사용 */
        Properties properties = new Properties();

        properties.setProperty("driver", "oracle.jdbc.driver.OracleDriver");
        properties.setProperty("url", "jdbc:oracle:thin:@127.0.0.1:1521:xe");
        properties.setProperty("user", "student");
        properties.setProperty("password", "student");

        System.out.println(properties);
    }
}
