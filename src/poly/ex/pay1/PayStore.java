package poly.ex.pay1;

public class PayStore {

    //결제 수단 추가시 변하는 부분
    public static Pay findPay(String option) {
        if (option.equals("kakao")) {
            return new KakaoPay1();
        } else if (option.equals("naver")) {
            return new NaverPay1();
        } else {
            return new DefaultPay1();
        }
    }
}
