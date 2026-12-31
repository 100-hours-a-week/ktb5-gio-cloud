public class Device {
    String name = "내 폰";
    int battery = 50;

    void useBattery(int amount){
        battery = battery - amount;
        if (battery < 0){
            battery = 0;
        }
        System.out.println("남은 배터리: " + battery + "%");
    }
}
