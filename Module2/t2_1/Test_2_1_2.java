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

