package t1_7;

import java.util.Scanner;

public class TestAdd_1_7_num3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.print(i * 2 + " ");
        }
    }
}
//Так как поначалу мы задачли нечетное число, значит
//нужно умножить его на 2 и прописать в цикле, тогда мы получим полседовательность четных чисел, которые нам и нужны

//Дополнительный Тест из 8 вопросов 1.7 Задача 3