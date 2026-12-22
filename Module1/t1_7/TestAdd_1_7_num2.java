package t1_7;

import java.util.Scanner;

public class TestAdd_1_7_num2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int a = in.nextInt();
        int b = in.nextInt();

        boolean isPositive = true;

        if (a < 0) {
            a = -a;
            isPositive = !isPositive;
        }
        if (b < 0) {
            b = -b;
            isPositive = !isPositive;
        }

        int result = 0;
        for (int i = 0; i < b; i++) {
            result += a;
        }

        if (!isPositive) {
            result = -result;
        }

        System.out.println(result);
    }
}
//Так как сложение чисел в цикле это и есть умножение, благодаря этому задача имеет решение.

//Дополнительный Тест из 8 вопросов 1.7 Задача 2