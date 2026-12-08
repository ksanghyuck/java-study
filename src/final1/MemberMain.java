package final1;

public class MemberMain {
    public static void main(String[] args) {
        Member member = new Member("My id", "kim");
        member.print();
        member.changeData("dd", "kang");
        member.print();
    }
}
