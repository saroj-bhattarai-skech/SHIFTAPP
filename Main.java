import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int hourlyWage = 1200;

        ArrayList<Shift> shifts = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("=== シフト管理 ===");
            System.out.println("1. シフトを登録");
            System.out.println("2. 一覧を見る");
            System.out.println("3. 給料を計算");
            System.out.println("0. 終了");
            System.out.print("番号を入力: ");
            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                System.out.print("日付(例 12/1): ");
                String date = scanner.nextLine();
                System.out.print("開始時間(例 17:00): ");
                LocalTime start = LocalTime.parse(scanner.nextLine());
                System.out.print("終了時間(例 22:30): ");
                LocalTime end = LocalTime.parse(scanner.nextLine());
                shifts.add(new Shift(date, start, end));
                System.out.println("登録しました!");
            } else if (choice.equals("2")) {
                for (Shift s : shifts) {
                    System.out.println(s.getDate() + ": " + s.getHours() + "時間");
                }
            } else if (choice.equals("3")) {
                double total = 0;
                for (Shift s : shifts) {
                    total += hourlyWage * s.getHours();
                }
                System.out.println("合計: " + total + "円");
            } else if (choice.equals("0")) {
                System.out.println("終了します");
                break;
            } else {
                System.out.println("1、2、3、0のどれかを入力してください");
            }
        }
    }
}












