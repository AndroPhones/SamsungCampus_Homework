package t1_7;

import java.util.Scanner;

public class TestAdd_1_7_num1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();

        for (int i = 1; i <= n; i++) {
            int height = in.nextInt();

            if (height <= 437) {
                System.out.println("Crash " + i);
                return;
            }
        }

        System.out.println("No crash");
    }
}
//Так как с помощью цикла for и условием, где height не должен превсходить 437.
//Исходя из этого, задача имеет решение

//Дополнительный Тест из 8 вопросов 1.7 Задача 1