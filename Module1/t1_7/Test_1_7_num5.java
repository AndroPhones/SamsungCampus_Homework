package t1_7;

import java.util.Scanner;

public class Test_1_7_num5 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        int counter = 0;

        while (n > 0) {
            n = n / 2;
            counter++;
        }

        System.out.println(counter);
    }
}

