package DE001.Cau1;

import java.util.Scanner;

public class Cau1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // PHẦN 1 : TÁCH SỐ VÀ TÍNH TỔNG
        System.out.print("Nhập vào một chuỗi ký tự hỗn hợp: ");
        String input = sc.nextLine();

        String[] numbers = input.split("\\D+");
        int sum = 0;

        for (String s : numbers) {
            if (!s.isEmpty()) {
                sum += Integer.parseInt(s);
            }
        }
        System.out.println("=> Tổng các số tìm thấy: " + sum);

        // PHẦN 2 : ĐẾM LẦN XUẤT HIỆN CỦA KÝ TỰ
        System.out.print("\nNhập chuỗi để đếm số lượng ký tự: ");
        String in = sc.nextLine();

        boolean[] isChecked = new boolean[in.length()];

        for (int j = 0; j < in.length(); j++) {
            if (isChecked[j]) continue;

            int count = 1;
            char ch = in.charAt(j);

            for (int k = j + 1; k < in.length(); k++) {
                if (in.charAt(k) == ch) {
                    count++;
                    isChecked[k] = true;
                }
            }
            System.out.println("Ký tự '" + ch + "' xuất hiện: " + count + " lần");
        }

        sc.close();
    }
}