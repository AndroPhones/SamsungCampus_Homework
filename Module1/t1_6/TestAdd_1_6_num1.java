package t1_6;

import java.util.Scanner;

public class TestAdd_1_6_num1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int month = in.nextInt();

        switch(month) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                System.out.println(31);
                break;
            case 4:
            case 6:
            case 9:
            case 11:
                System.out.println(30);
                break;
            case 2:
                System.out.println(28);
                break;
            default:
                System.out.println(0);
        }
    }
}
//С помощью оператора switch case мы определяем кол - во дней в месяцах

//Дополнительный Тест из 6 вопросов 1.6 Задача 1