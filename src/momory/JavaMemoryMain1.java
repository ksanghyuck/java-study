package momory;

public class JavaMemoryMain1 {

    public static void main(String[] args) {
        System.out.println("시작");
        method1(5);
        System.out.println("끝");
    }

    static void method1(int m1) {
        System.out.println("시작1");
        int cal = m1 * 2;
        method2(cal);
        System.out.println("끝1");
    }

    static void method2(int m2) {
        System.out.println("시작2");

        System.out.println("끝2");
    }
}
