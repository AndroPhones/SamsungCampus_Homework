package t1_6;

import java.util.Scanner;

public class TestAdd_1_6_num4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int b = in.nextInt();
        int c = in.nextInt();

        int max = a;

        if (b > max) {
            max = b;
        }
        if (c > max) {
            max = c;
        }

        System.out.println(max);
    }
}
//Мы предполагаем что a = max и опираемся через это предположение, что приводит к решению

//Дополнительный Тест из 6 вопросов 1.6 Задача 4