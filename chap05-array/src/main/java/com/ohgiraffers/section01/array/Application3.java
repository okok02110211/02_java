package com.ohgiraffers.section01.array;

public class Application3 {
    public static void main(String[] args) {
        /* 배열에 초기화 되는 자료형 별 기본 값을 이해할 수 있다. */

        /* 지역 변수(stack에 할당)는 초기화 되어야만 사용할 수 있다. */
        int num;
//        System.out.println(num);

        /* heap 영역에 할당 될 경우 자료형에 따른 초기값이 설정 되어 할당 된다.
        * 정수 : 0, 실수 : 0.0, 논리 : false, 문자 : \u0000, 참조 : null
        * */
        int[] iarr = new int[10];
        for(int i : iarr) {
            System.out.print(i + " ");
        }

        String[] sarr = new String[5];
        for(String s : sarr) {
            System.out.print(s + " ");
        }

        /* 기본 값 외의 정해진 값으로 초기화 하면서 배열을 생성하고 싶은 경우 */
        int[] iarr1 = new int[]{1, 2, 3, 4, 5};
        int[] iarr2 = {1, 2, 3, 4, 5};
        for(int i : iarr1) {
            System.out.print(i + " ");
        }

    }
}
