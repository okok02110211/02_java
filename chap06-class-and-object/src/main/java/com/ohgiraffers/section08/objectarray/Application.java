package com.ohgiraffers.section08.objectarray;

public class Application {
    public static void main(String[] args) {
        Car[] cars = new Car[5];

        System.out.println(cars);               // stack 영역에 생성 된 레퍼런스 변수 (주소값 담김)
        System.out.println(cars[0]);            // heap 영역에 생성 된 레퍼런스 배열은 아직 비어있음 (null)
//        cars[0].driveMaxSpeed();              // NullPointerException 발생

        cars[0] = new Car("페라리", 300);
        cars[1] = new Car("람보르기니", 300);
        cars[2] = new Car("롤스로이스", 300);
        cars[3] = new Car("부가티베이론", 300);
        cars[4] = new Car("포터", 300);

        /* 배열은 반복문을 통해 일괄 처리가 가능하다는 장점 */
        for(int i = 0; i < cars.length; i++) {
            cars[i].driveMaxSpeed();
        }

        /* 향상 된 for문으로 다시 작성 */
        for(Car car : cars) {
            car.driveMaxSpeed();
        }

        /* 객체배열도 할당과 동시에 초기화 가능 */
        Car[] cars2 = {
                new Car("부가티베이론", 300),
                new Car("페라리", 300),
                new Car("포터", 300)
        };

    }
}
