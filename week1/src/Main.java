import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SmartPhone myPhone = new SmartPhone();

        System.out.println("=== 배터리 생존기 ===");

        while(myPhone.battery > 0) {
            System.out.println();
            System.out.println("1.전화 2.유튜브 3.인스타그램 4.종료");
            System.out.print("> ");
            String choice = sc.nextLine();

            if (choice.equals("1")) {
                myPhone.call();
            } else if (choice.equals("2")) {
                myPhone.watchYoutube();
            } else if (choice.equals("3")) {
                myPhone.openInstagram();
            } else if (choice.equals("4")) {
                break;
            } else {
                System.out.println("1~4 중에 골라주세요,");
            }
        }

        System.out.println("게임 끝! 남은 배터리: " + myPhone.battery + "%");
    }
}
