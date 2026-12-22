package t1_7;

import java.util.Scanner;

public class Test_1_7_num10 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();

        int x = n + 1;

        while (true) {
            boolean isPrime = true;

            for (int d = 2; d * d <= x; d++) {
                if (x % d == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                System.out.println(x);
                break;
            }

            x++;
        }
    }
}

