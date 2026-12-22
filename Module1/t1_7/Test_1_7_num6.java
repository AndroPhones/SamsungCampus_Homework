package t1_7;

import java.util.Scanner;

public class Test_1_7_num6 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        int sum = 0;
        int i = 25;

        while (i <= n) {
            if (i % 2 == 0) {
                sum += i;
            }
            i++;
        }

        System.out.println(sum);
    }
}
//Создаем счетчик и сумму, прописываем условие i % 2 == 0, и соответсвенно будет
// sum += i который мы и выведем в ответ

//Тест из 10 вопросов 1.7 Задача 6