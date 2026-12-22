public boolean check(ThreeIntegers three) {
    long a = Long.parseLong(three.t1.toString());
    long b = Long.parseLong(three.t2.toString());
    long c = Long.parseLong(three.t3.toString());

    if (a <= 0 || b <= 0 || c <= 0) {
        return false;
    }

    return a * a + b * b == c * c ||
           a * a + c * c == b * b ||
           b * b + c * c == a * a;
}
