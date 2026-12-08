package poly.basic;

public class CastingMain3 {

    public static void main(String[] args) {
        Child child = new Child();
        Parent parent1 = (Parent) child; //업캐스팅은 생략가능, 생략권장 왜냐하면 child의 인스턴스에 이미 Parent타입이 포함한다 부모니까.
        Parent parent2 = child; // 업캐스팅 생략.

        parent1.parentMethod();
        parent2.parentMethod();
    }
}
