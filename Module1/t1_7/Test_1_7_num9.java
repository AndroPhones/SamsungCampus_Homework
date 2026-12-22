package t1_7;

import java.util.Scanner;

public class Test_1_7_num9 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();

        int min = 9;

        while (n > 0) {
            int d = n % 10;


            if (d != 0 && d < min) {
                min = d;
            }

            n = n / 10;
        }

        System.out.println(min);
    }
}
//Мы сначала взяли за min цифру в числе 9, и содаем цикл, в котором
//Смотрим цифры числа и если какое то меньше min, то оно им становится, тем самым мы решаем задачу

//Тест из 10 вопросов 1.7 Задача 9