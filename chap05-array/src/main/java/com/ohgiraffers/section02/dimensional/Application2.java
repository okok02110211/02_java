package com.ohgiraffers.section02.dimensional;

public class Application2 {
    public static void main(String[] args) {
        /* 2차원 가변 배열을 선언 및 할당하여 사용할 수 있다. */

        /* 가변 배열의 경우 각 인덱스 별 1차원 배열을 별도로 할당해야 한다. */
        int[][] arr = new int[3][];

        System.out.println(arr);            // 3행 레퍼런스 배열을 참조하는 주소 값 (stack)
        System.out.println(arr[0]);         // 레퍼런스 배열의 0번 인덱스, 현재는 null (heap)
//        System.out.println(arr[0][0]);      // 존재하지 않으므로 NullPointerException

        arr[0] = new int[2];
        arr[1] = new int[3];
        int[] temp = new int[4];
        arr[2] = temp;

        /* 가변 배열 공간에 값을 담고 출력하기 위한 반복문
        * 정변 배열에서 사용한 반복문 조건과 동일하게 사용 */
        int value = 0;
        for(int i = 0; i < arr.length; i++) {
            for(int j = 0; j < arr[i].length; j++) {
                arr[i][j] = value++;
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

        /* 배열이 가지는 인덱스를 초과해서 요청하게 되면
        * java.lang.ArrayIndexOutOfBoundsException 이 발생한다.
        * 인덱스는 길이 - 1 임을 잊지말고 조건 작성하기!!
        * */

    }
}
