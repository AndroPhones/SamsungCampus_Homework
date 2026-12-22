package t1_7;

import java.util.Scanner;

public class TestAdd_1_7_num5 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        int sum = 0;

        while (n > 0) {
            sum += n % 10;
            n = n / 10;
        }

        System.out.println(sum);
    }
}
//Так как поначалу у нас число n. И в цикле заводим что n = n / 10 и благдаря остатку от деления дополнительно, мы получаем
// цифру в десятичной записи числа

//Дополнительный Тест из 8 вопросов 1.7 Задача 5