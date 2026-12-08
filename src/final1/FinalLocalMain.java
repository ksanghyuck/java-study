package final1;

public class FinalLocalMain {

    public static void main(String[] args) {
        //final 지역 변수
        final int data1;
        data1 = 10;
        //data1 = 20;

        final int data2 = 10;
        //data2 = 20
        method(10);

    }

    static void method(final int data) {
        //data = 20; // 컴파일 오류
    }
}
