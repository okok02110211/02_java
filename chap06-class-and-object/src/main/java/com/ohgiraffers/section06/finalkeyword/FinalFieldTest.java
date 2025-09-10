package com.ohgiraffers.section06.finalkeyword;

public class FinalFieldTest {
    /* non static field에 final 키워드를 사용하는 경우
    * 초기 인스턴스 생성 시 기본 값 0이 필드에 들어가게 되는데
    * 값 변경이 불가능해지므로 선언과 동시에 초기화 해줘야 한다. */
//    private final int NON_STATIC_NUM;
    private final int NON_STATIC_NUM = 1;
    private final String NON_STATIC_STRING;

    public FinalFieldTest (String nonStaticString) {
        this.NON_STATIC_STRING = nonStaticString;
    }

    /* static field에 final 키워드 사용하는 경우 */
//    private static final int STATIC_NUM;
    private static final int STATIC_NUM = 1;
    private static final String STATIC_STRING;
    /* static 필드는 생성자 초기화가 불가능하며 static 초기화 블럭을 활용할 수 있다. */
    static {
        STATIC_STRING = "홍길동";
    }










}
