package t1_7;

import java.util.Scanner;

public class TestAdd_1_7_num4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int a = in.nextInt();
        int b = in.nextInt();
        int c = in.nextInt();
        int d = in.nextInt();

        boolean found = false;

        for (int i = 10000; i <= 99999; i++) {
            if (i % a == b && i % c == d) {
                System.out.print(i + " ");
                found = true;
            }
        }

        if (!found) {
            System.out.println("-1");
        }
    }
}

