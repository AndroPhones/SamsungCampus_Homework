package t1_6;

import java.util.Scanner;

public class Test_1_6_num3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();

        if (n % 100 >= 11 && n % 100 <= 14) {
            System.out.println(n + " TORTOV");
        } else if (n % 10 == 1) {
            System.out.println(n + " TORT");
        } else if (n % 10 >= 2 && n % 10 <= 4) {
            System.out.println(n + " TORTA");
        } else {
            System.out.println(n + " TORTOV");
        }
    }
}

