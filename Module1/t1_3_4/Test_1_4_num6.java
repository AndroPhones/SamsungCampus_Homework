package t1_3_4;

import java.util.Scanner;
public class Test_1_4_num6 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();

        System.out.println(n & (n - 1));
    }
}

