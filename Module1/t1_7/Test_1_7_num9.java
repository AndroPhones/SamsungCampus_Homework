package t1_7;

import java.util.Scanner;

public class Test_1_7_num9 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();

        int min = 9;

        while (n > 0) {
            int d = n % 10;


            if (d != 0 && d < min) {
                min = d;
            }

            n = n / 10;
        }

        System.out.println(min);
    }
}

