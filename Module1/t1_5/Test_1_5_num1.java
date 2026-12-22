package t1_5;

import java.util.Scanner;
import java.util.Locale;

public class Test_1_5_num1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        in.useLocale(Locale.US);
        double x = in.nextDouble();

        System.out.println(3 <= x && x <= 8 ? "true":"false");
    }
}

