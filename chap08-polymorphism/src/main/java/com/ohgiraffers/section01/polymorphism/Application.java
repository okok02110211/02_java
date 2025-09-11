package com.ohgiraffers.section01.polymorphism;

public class Application {
    public static void main(String[] args) {
        /* Rabbit은 Rabbit이기도 하지만 Animal 이기도 하다.
        * Tiger는 Tiger이기도 하지만 Animal 이기도 하다.
        * */

        /* 부모타입의 레퍼런스 변수를 통해 자식타입의 인스턴스를 참조할 수 있다. */
        Animal a1 = new Rabbit();
        Animal a2 = new Tiger();

        /* 자식타입의 레퍼런스 변수는 부모타입의 인스턴스를 참조할 수 없다.
        * Animal 인스턴스는 Rabbit, Tiger 타입이 아니다. */
//        Rabbit r1 = new Animal();
//        Tiger t1 = new Animal();

        /* 컴파일 당시에는 해당 타입(Animal)의 메소드와 연결이 되어 있다가 (정적 바인딩)
        * 런타임 당시 실제 객체(Rabbit or Tiger)가 가진 오버라이딩 된 메소드로
        * 바인딩이 바뀌어 동작 (동적 바인딩) */
        a1.cry();
        a2.cry();

        /* 현재 레퍼런스 변수 타입은 Animal 이기 때문에 Rabbit, Tiger 에만 작성한 메소드 호출 불가 */
//        a1.jump();
//        a2.bite();

        /* Animal 타입을 Rabbit or Tiger 타입으로 형변환하면 각 메소드 호출 가능 */
        ((Rabbit)a1).jump();
        ((Tiger)a2).bite();

        /* 타입 형변환을 잘못하는 경우 java.lang.ClassCastException 발생 */
//        ((Tiger)a1).bite();

        /* 레퍼런스 변수가 참조하는 실제 인스턴스가 원하는 타입과 맞는지 비교하는 instanceof 연산자 */
        System.out.println("a1이 Rabbit인지 확인 : " + (a1 instanceof Rabbit));
        System.out.println("a1이 Tiger인지 확인 : " + (a1 instanceof Tiger));
        System.out.println("a2이 Rabbit인지 확인 : " + (a2 instanceof Rabbit));
        System.out.println("a2이 Tiger인지 확인 : " + (a2 instanceof Tiger));
        /* 상속 받은 타입도 모두 가지고 있으므로 true */
        System.out.println("a1이 Animal인지 확인 : " + (a1 instanceof Animal));
        System.out.println("a1이 Object인지 확인 : " + (a1 instanceof Object));
        System.out.println("a2이 Animal인지 확인 : " + (a2 instanceof Animal));
        System.out.println("a2이 Object인지 확인 : " + (a2 instanceof Object));

        /* 해당 타입이 맞는 경우에만 클래스 형변환을 수행하도록 안전하게 코드 작성 */
        if(a1 instanceof Rabbit) ((Rabbit)a1).jump();
        if(a2 instanceof Tiger) ((Tiger)a2).bite();

        /* up casting : 상위 타입으로 변환      (묵시적, 자동 형변환)
        *  down casting : 하위 타입으로 변환    (명시적, 강제 형변환)
        * */
        Animal animal = (Animal) new Rabbit();  // Rabbit -> Animal up casting (자동 형변환)
        Rabbit rabbit = (Rabbit) animal;        // Animal -> Rabbit down casting (강제 형변환)
    }
}
