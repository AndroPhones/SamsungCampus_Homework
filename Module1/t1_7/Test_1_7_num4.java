package t1_7;

import java.util.Scanner;

public class Test_1_7_num4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int a = in.nextInt();
        int b = in.nextInt();

        int quotient = 0;

        while (a >= b) {
            a = a - b;
            quotient++;
        }

        System.out.println(quotient + " " + a);
    }
}
//Вычитание в цикле это и есть деление, благодаря этому мы решаем задачу

//Тест из 10 вопросов 1.7 Задача 4