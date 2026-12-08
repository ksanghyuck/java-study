package static2;

public class DecoData {

    private int instanceValue;
    private static int staticValue;

    public static void staticCall() {
        //instanceValue++; // static은 클래스에존재한다 그렇기때문에 객체를 생성하지않고
        //instanceMethod();

        staticValue++;
        staticMethod();
    }

    public void InstanceCall() {
        instanceValue++;
        instanceMethod();

        staticValue++;
        staticMethod();

    }

    private void instanceMethod() {
        System.out.println("InstanceCall = " +  instanceValue);
    }

    private static void staticMethod() {
        System.out.println("staticCall = " + staticValue);
    }

    //매개변수 직접전달하면 정적메서드 사용가능
    public static void staticCall(DecoData data) {
        data.instanceValue++;
        data.InstanceCall();

    }
}
