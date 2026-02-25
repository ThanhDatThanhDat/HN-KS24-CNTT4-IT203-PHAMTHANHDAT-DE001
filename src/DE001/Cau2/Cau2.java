package DE001.Cau2;

import java.util.Scanner;

public class Cau2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // PHẦN 1 : ĐẾM SỐ LẦN XUẤT HIỆN CỦA TỪNG PHẦN TỬ
        System.out.print("Nhập số phần tử của mảng : ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        boolean[] isChecked = new boolean[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Nhập phần tử thứ " + (i + 1) + ": ");
            arr[i] = sc.nextInt();
        }

        System.out.println("Kết quả đếm:");
        for (int j = 0; j < n; j++) {
            if (isChecked[j]) continue;

            int count = 1;
            for (int k = j + 1; k < n; k++) {
                if (arr[j] == arr[k]) {
                    count++;
                    isChecked[k] = true;
                }
            }
            System.out.println("Số " + arr[j] + " xuất hiện: " + count + " lần");
        }

        // PHẦN 2 : TÌM PHẦN TỬ LẶP LẠI
        System.out.print("\nNhập số phần tử của mảng : ");
        int m = sc.nextInt();
        int[] arr2 = new int[m];
        boolean[] isChecked2 = new boolean[m];
        boolean[] printed = new boolean[m];

        for (int i = 0; i < m; i++) {
            System.out.print("Nhập phần tử thứ " + (i + 1) + ": ");
            arr2[i] = sc.nextInt();
        }

        System.out.print("Các phần tử bị lặp lại trong mảng là: ");
        boolean has = false;

        for (int j = 0; j < m; j++) {
            if (isChecked2[j]) continue;

            int count = 1;
            for (int k = j + 1; k < m; k++) {
                if (arr2[j] == arr2[k]) {
                    count++;
                    isChecked2[k] = true;
                }
            }
            if (count > 1) {
                System.out.print(arr2[j] + " ");
                has = true;
            }
        }

        if (!has) System.out.print("Không có phần tử nào lặp lại.");

        System.out.println();
        sc.close();
    }
}