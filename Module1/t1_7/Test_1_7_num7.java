package t1_7;

import java.util.Scanner;

public class Test_1_7_num7 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        int count = 0;

        while (n > 0) {
            n = n / 10;
            count++;
        }

        System.out.println(count);
    }
}
//Создаем счетчик и прописываем цикл в котором число n делиться на 10 пока n > 0, что и является решением

//Тест из 10 вопросов 1.7 Задача 7