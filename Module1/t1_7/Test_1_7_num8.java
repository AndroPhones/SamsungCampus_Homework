package t1_7;

import java.util.Scanner;

public class Test_1_7_num8 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();

        int result = 0;

        while (n > 0) {
            int d = n % 10;

            if (d % 2 != 0) {
                result = d;
                break;
            }

            n = n / 10;
        }

        if (result != 0) {
            System.out.println(result);
        } else {
            System.out.println("NO");
        }
    }
}
//Создаем переменную result. Дальше прописываем в цикле условия и берем цифру чила n, проверяя, четная ли она
//Если нечетное, тогда записываем это в result, и благодаря этому мы и идем дальше тем самым решая задачу

//Тест из 10 вопросов 1.7 Задача 8