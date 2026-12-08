package static2;


import static1.Data3;

import static static2.DecoData.staticCall;


public class DecoDataMain {
    public static void main(String[] args) {
        System.out.println("1 정적 호출");
        staticCall();

        System.out.println("2 인스턴스 호출");
        DecoData data = new DecoData();
        data.InstanceCall();

        System.out.println("3. 인스턴스 호출");
        DecoData data1 = new DecoData();
        data1.InstanceCall();

        //추가 인스턴스를통한접근
        DecoData data3 = new DecoData();
        data3.staticCall();

        DecoData data2 = new DecoData();
        staticCall(data2);
    }
}
