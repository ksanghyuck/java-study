package poly.basic;

public class CastingMain {

    public static void main(String[] args) {
        //부모 변수가 자식 인스턴스 참조(다형적 참조)
        Parent poly = new Child();
        //poly.childMethod(); 자식 기능호출 불가능

        //다운캐스팅(부모타입을 자식타입으로 다운
        Child child = (Child) poly;
        child.childMethod();
    }
}
