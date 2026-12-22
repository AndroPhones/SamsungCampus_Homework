package t1_7;

import java.util.Scanner;

public class Test_1_7_num1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int count = 0;

        while (true) {
            int num = in.nextInt();

            if (num < 0) {
                System.out.println(count + 1);
                break;
            }

            count++;
        }
    }
}
//Создаем цикл какой нужен в условии, и когда нам попадется отрицательное число, мы прерываем цикл

//Тест из 10 вопросов 1.7 Задача 1