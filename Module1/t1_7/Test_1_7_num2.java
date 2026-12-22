package t1_7;

import java.util.Scanner;

public class Test_1_7_num2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int sum = 0;

        while (true) {
            int n = in.nextInt();
            if (n > 10) {
                sum += n;
            }
            if (n % 5 == 0) {
                break;
            }
        }

        System.out.println(sum);
    }
}

