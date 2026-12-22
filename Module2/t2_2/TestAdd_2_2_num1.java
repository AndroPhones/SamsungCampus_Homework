class Printer {
    public static void print(int x) {
        System.out.print(x);
    }

    public static void print(double x) {
        System.out.print(x);
    }

    public static void print(int[] a) {
        System.out.print("[");
        for (int i = 0; i < a.length; i++) {
            if (i > 0) {
                System.out.print(",");
            }
            print(a[i]);
        }
        System.out.print("]");
    }

    public static void print(double[] a) {
        System.out.print("[");
        for (int i = 0; i < a.length; i++) {
            if (i > 0) {
                System.out.print(",");
            }
            print(a[i]);
        }
        System.out.print("]");
    }
}
