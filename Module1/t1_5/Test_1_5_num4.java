package t1_5;

import java.util.Scanner;

public class Test_1_5_num4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        System.out.println(((100 <= a && a <= 999) && a % 5== 0 && a > 0) ? "true":"false");
    }
}

