package t1_7;

import java.util.Scanner;

public class Test_1_7_num10 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();

        int x = n + 1;

        while (true) {
            boolean isPrime = true;

            for (int d = 2; d * d <= x; d++) {
                if (x % d == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                System.out.println(x);
                break;
            }

            x++;
        }
    }
}
//Мs задаем число x = n + 1 и flag с true. После создаем цикл в котором
// d = 2 и квадрат d меньше или равен x. И если x % d == 0 то flag == false

//Тест из 10 вопросов 1.7 Задача 10