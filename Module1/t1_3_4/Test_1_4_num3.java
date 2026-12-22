package t1_3_4;

import java.util.Scanner;
public class Test_1_4_num3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int i = in.nextInt();

        System.out.println(a | (1 << i));
    }
}

