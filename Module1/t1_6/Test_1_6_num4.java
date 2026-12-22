package t1_6;

import java.util.Scanner;

public class Test_1_6_num4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double a = in.nextDouble();
        double b = in.nextDouble();

        if (a == 0) {
            if (b > 0) {
                System.out.println("any x");
            } else {
                System.out.println("no such x");
            }
        } else if (a > 0) {
            double r = -b / a;
            if (r < 0) {
                System.out.println("any x");
            } else if (r == 0) {
                System.out.println("x<0.0 or x>0.0");
            } else {
                String left = String.format("%.1f", -r);
                String right = String.format("%.1f", r);
                System.out.println("x<" + left + " or x>" + right);
            }
        } else {
            double r = -b / a;
            if (r <= 0) {
                System.out.println("no such x");
            } else {
                String left = String.format("%.1f", -r);
                String right = String.format("%.1f", r);
                System.out.println(left + "<x<" + right);
            }
        }
    }
}
// Здесь мы рассматриваем случаи когда:
// A == 0 => B > 0 ;
// A > 0 => At + B > 0 => t > -B / A
// A < 0 => At + B > 0 => A·t > -B => t < -B/A

//Тест из 4 вопросов 1.6 Задача 4