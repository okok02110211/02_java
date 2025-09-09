package com.ohgiraffers.section03.copy;

import java.util.Arrays;

public class Application1 {
    public static void main(String[] args) {
        /* 얕은 복사에 대해 이해할 수 있다. */

        /* 원본 배열 */
        int[] origin = {1, 2, 3, 4, 5};

        /* 얕은 복사 */
        int[] copy = origin;

        /* hashCode로 확인 */
        System.out.println(origin.hashCode());
        System.out.println(copy.hashCode());

        /* Arrays.toString(배열) : 배열의 데이터를 정해진 양식의 문자열로 반환하는 메소드 */
        System.out.println(Arrays.toString(origin));
        System.out.println(Arrays.toString(copy));

        origin[2] = 99;

        /* 동일 배열이기 때문에 origin을 통해 변경해도 copy도 변경 되어 있음 */
        System.out.println(Arrays.toString(origin));
        System.out.println(Arrays.toString(copy));

    }
}
