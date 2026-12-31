public class Phone extends Device{
    String phoneNumber = "010-1234-5678";

    void call(){
        System.out.println("전화를 걸었습니다.");
        useBattery(10);
    }
}
