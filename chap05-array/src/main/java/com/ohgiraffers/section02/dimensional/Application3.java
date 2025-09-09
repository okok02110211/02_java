package com.ohgiraffers.section02.dimensional;

public class Application3 {
    public static void main(String[] args) {
        /* 2차원 배열의 선언과 할당 및 초기화를 동시에 수행 */

        /* 정변 배열 */
        int[][] arr = { {1, 2, 3, 4, 5}, {6, 7, 8, 9, 10}, {11, 12, 13, 14, 15} };
        /* 가변 배열 */
        int[][] arr2 = { {1, 2}, {3, 4, 5}, {6, 7, 8, 9} };

        /* 미리 할당 된 1차원 배열을 2차원 배열로 묶기 */
        int[] iarr = {1, 2, 3};
        int[] iarr2 = {4, 5, 6};
        int[][] arr3 = { iarr, iarr2 };
    }
}
