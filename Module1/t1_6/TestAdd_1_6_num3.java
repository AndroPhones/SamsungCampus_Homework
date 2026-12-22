package t1_6;

import java.util.Scanner;

public class TestAdd_1_6_num3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int x = in.nextInt();

        int hundreds = x / 100;
        int tens = (x / 10) % 10;
        int units = x % 10;

        String result = "";

        if (hundreds == 1) {
            result += "C";
        }

        switch (tens) {
            case 1:
                result += "X"; break;
            case 2:
                result += "XX"; break;
            case 3:
                result += "XXX"; break;
            case 4:
                result += "XL"; break;
            case 5:
                result += "L"; break;
            case 6:
                result += "LX"; break;
            case 7:
                result += "LXX"; break;
            case 8:
                result += "LXXX"; break;
            case 9:
                result += "XC"; break;
        }

        switch (units) {
            case 1:
                result += "I"; break;
            case 2:
                result += "II"; break;
            case 3:
                result += "III"; break;
            case 4:
                result += "IV"; break;
            case 5:
                result += "V"; break;
            case 6:
                result += "VI"; break;
            case 7:
                result += "VII"; break;
            case 8:
                result += "VIII"; break;
            case 9:
                result += "IX"; break;
        }

        System.out.println(result);
    }
}
//Мы затрагиваем 3 цифры - единицы, десятки, сотни и используем switch case для решения

//Дополнительный Тест из 6 вопросов 1.6 Задача 2