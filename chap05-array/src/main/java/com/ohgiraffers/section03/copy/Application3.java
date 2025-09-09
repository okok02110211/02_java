package com.ohgiraffers.section03.copy;

import java.util.Arrays;

public class Application3 {
    public static void main(String[] args) {
        /* 깊은 복사를 이해하고 활용할 수 있다. */

        /* 원본 배열 */
        int[] origin = {1, 2, 3, 4, 5};

        /* 1. for문 */
        int[] copy1 = new int[10];
        for(int i = 0; i < origin.length; i++) {
            copy1[i] = origin[i];
        }
        System.out.println("=== origin ===");
        print(origin);
        System.out.println("=== copy1 ===");
        print(copy1);

        /* Object의 clone 메소드
        * : 온전히 동일한 길이, 동일한 값을 가진 배열의 복제본을 생성 */
        int[] copy2 = origin.clone();
        System.out.println("=== copy2 ===");
        print(copy2);

        /* System의 arraycopy 메소드 */
        int[] copy3 = new int[10];
        System.arraycopy(origin, 0, copy3, 3, origin.length);
        System.out.println("=== copy3 ===");
        print(copy3);

        /* Arrays의 copyOf 메소드 */
        int[] copy4 = Arrays.copyOf(origin, 7);
        int[] copy5 = Arrays.copyOf(origin, 3);
        System.out.println("=== copy4 ===");
        print(copy4);
        System.out.println("=== copy5 ===");
        print(copy5);

    }

    public static void print(int[] arr) {
        System.out.println("arr.hashCode() : " + arr.hashCode());
        System.out.println("Arrays.toString(arr) : " + Arrays.toString(arr));
    }







}
