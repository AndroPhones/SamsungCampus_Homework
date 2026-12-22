package t1_7;

import java.util.Scanner;

public class TestAdd_1_7_num6 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();

        int prev = n % 10;
        n = n / 10;

        while (n > 0) {
            int current = n % 10;

            if (current == prev) {
                System.out.println("YES");
                return;
            }

            prev = current;
            n = n / 10;
        }

        System.out.println("NO");
    }
}
