public class SmartPhone extends Phone {
    boolean savingMode = false;

    void watchYoutube() {
        System.out.println("유튜브를 봤습니다.");
        useBattery(15);
    }

    void openInstagram(){
        System.out.println("인스타그램을 봤습니다.");
        useBattery(10);
    }
}
