package com.ohgiraffers.section03.overriding;

public class SubClass extends SuperClass {
    /* 메소드명, 리턴 타입, 매개변수의 타입&개수&순서 일치해야 성립 */
    @Override
//    public void method2(int num) {}
//    public int method(int num) { return 0; }
//    public void method(String str) {}
    public void method(int num) {}

    /* private 메소드는 오버라이딩 불가 */
//    @Override
//    private void privateMethod() {}

    /* final 메소드는 오버라이딩 불가 */
//    @Override
//    public void finalMethod() {}

    /* protected -> default 변경 : 보다 좁은 범위로 변경하는 것은 불가능 */
    //    @Override
//    void protectedMethod() {}

    /* protected -> public 변경 : 보다 넓은 범위로 변경하는 것은 가능 */
    @Override
    public void protectedMethod() {}



}
