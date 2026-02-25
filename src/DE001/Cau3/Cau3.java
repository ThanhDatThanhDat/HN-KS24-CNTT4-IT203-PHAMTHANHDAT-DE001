package DE001.Cau3;

import java.util.Scanner;

public class Cau3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập số phần tử của mảng A : ");
        int a = sc.nextInt();
        int[] arr = new int[a];
        for (int i=0; i<arr.length; i++){
            System.out.print("Nhập phần tử " + (i+1) + " của mảng A : ");
            arr[i] = sc.nextInt();
        }
        System.out.print("\n");
        System.out.print("Nhập số phần tử của mảng B : ");
        int b = sc.nextInt();
        int[] array = new int[b];
        for (int i=0; i<array.length; i++){
            System.out.print("Nhập phần tử " + (i+1) + " của mảng B : ");
            array[i] = sc.nextInt();
        }

        sc.close();
    }
}
