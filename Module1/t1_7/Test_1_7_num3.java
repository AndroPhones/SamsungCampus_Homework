package t1_7;

import java.util.Scanner;

public class Test_1_7_num3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int sum = 0;
        while (true) {
            int n = in.nextInt();

            if (n > 99 || n < 10) {
                break;
            }

            sum += n / 10 + n % 10;
        }

        System.out.println(sum);
    }
}

