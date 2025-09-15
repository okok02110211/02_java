package com.ohgiraffers.section03.filterstream;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class Application4 {
    public static void main(String[] args) {
        /* ObjectInputStream/ObjectOutputStream
        * : 객체 단위 입출력 보조 스트림 */

        Member[] members = {
                new Member("user01", "pass01", 25, '여'),
                new Member("user02", "pass02", 30, '남'),
                new Member("user03", "pass03", 35, '여')
        };

        try (ObjectOutputStream oos
                     = new ObjectOutputStream(new FileOutputStream("member.txt"))) {

            for(Member member : members) {
                oos.writeObject(member);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }


    }
}
