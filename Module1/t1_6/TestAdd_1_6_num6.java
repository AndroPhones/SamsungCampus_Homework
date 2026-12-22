package t1_6;

import java.util.Scanner;

public class TestAdd_1_6_num6 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int b = in.nextInt();
        int c = in.nextInt();

        if (a >= b + c || b >= a + c || c >= a + b) {
            System.out.println("impossible");
        } else if (a * a == b * b + c * c || b * b == a * a + c * c || c * c == a * a + b * b) {
            System.out.println("right");
        } else if (a * a > b * b + c * c || b * b > a * a + c * c || c * c > a * a + b * b) {
            System.out.println("obtuse");
        } else {
            System.out.println("acute");
        }
    }
}
//Задача решается через теормеу пифагора и ее следствия

//Дополнительный Тест из 6 вопросов 1.6 Задача 6