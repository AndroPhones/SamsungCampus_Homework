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
//Так как нам помогает флаг в решении задачи, поначалу он false. Дальше, в цикле прописываем нужное условие и flag = true.
//А если flag = false то тогда вывести -1. Благодаря этому задача имеет решение.

//Дополнительный Тест из 8 вопросов 1.7 Задача 4