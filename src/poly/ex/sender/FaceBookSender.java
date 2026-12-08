package poly.ex.sender;

public class FaceBookSender implements Sender{
    @Override
    public void send(String massage) {
        System.out.println("SMS를 발송합니다: "+massage);
    }
}
