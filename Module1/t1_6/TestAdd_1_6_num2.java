package t1_6;

import java.util.Scanner;

public class TestAdd_1_6_num2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int m = in.nextInt();
        int d = in.nextInt();

        int daysBefore = 0;
        int maxDay = 0;

        switch (m) {
            case 1:  daysBefore = 0;   maxDay = 31; break;
            case 2:  daysBefore = 31;  maxDay = 28; break;
            case 3:  daysBefore = 59;  maxDay = 31; break;
            case 4:  daysBefore = 90;  maxDay = 30; break;
            case 5:  daysBefore = 120; maxDay = 31; break;
            case 6:  daysBefore = 151; maxDay = 30; break;
            case 7:  daysBefore = 181; maxDay = 31; break;
            case 8:  daysBefore = 212; maxDay = 31; break;
            case 9:  daysBefore = 243; maxDay = 30; break;
            case 10: daysBefore = 273; maxDay = 31; break;
            case 11: daysBefore = 304; maxDay = 30; break;
            case 12: daysBefore = 334; maxDay = 31; break;
            default:
                System.out.println(-1);
                return;
        }

        if (d < 1 || d > maxDay) {
            System.out.println(-1);
        } else {
            System.out.println(365 - (daysBefore + d));
        }
    }
}
//Мы переписали все случаи, какое кол - во дней осталось до нового года и сколько максимально дней в этом месяце

//Дополнительный Тест из 6 вопросов 1.6 Задача 2