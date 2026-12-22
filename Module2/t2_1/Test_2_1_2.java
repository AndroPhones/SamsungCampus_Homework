package t2_1;

import java.util.Scanner;

public class Test_2_1_2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int a = in.nextInt();
        System.out.println(Integer.toBinaryString(a));
        System.out.println(Integer.toOctalString(a));
        System.out.println(Integer.toHexString(a));

        byte b = (byte) a;
        int back = (int) b;

        if(b == a) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }

        short c = (short) a;
        int back1 = (int) c;

        if(c == a) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}
//Так как нам запрещено использвать MAX_VALUE у byte и short, то:
//Мы преорбразуем a в byte и засовываем в b, а после, в преобразуем b в int И засовываем в back
//И мы сравниваем, b == a ? Если число не влезает, тогда java отрезает лишние и первоначалное значение не будет совпадать.
//Аналогично и с short. Таким образом, нам не обязательно знать MAX_VALUE чтобы проверить, влезает ли число.

//Тест 2.1 Задача "Системы счисления"