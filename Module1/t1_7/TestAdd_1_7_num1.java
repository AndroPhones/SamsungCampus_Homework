package t1_7;

import java.util.Scanner;

public class TestAdd_1_7_num1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();

        for (int i = 1; i <= n; i++) {
            int height = in.nextInt();

            if (height <= 437) {
                System.out.println("Crash " + i);
                return;
            }
        }

        System.out.println("No crash");
    }
}

