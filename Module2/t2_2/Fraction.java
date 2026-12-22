package t2_2;

public class Fraction {
    private int numerator;
    private int denominator = 1;

    public Fraction(int numerator, int denominator) {
        this.numerator = numerator;
        if (denominator == 0) {
            System.out.println("Denominator can't be zero. Choose another one.");
            this.denominator = 1;
            return;
        }
        this.denominator = denominator;
    }

    public Fraction subtract(Fraction other) {
        int newNum = (this.numerator * other.denominator) - (other.numerator * this.denominator);
        int newDen = (this.denominator * other.denominator);
        return new Fraction(newNum, newDen);
    }

    public Fraction multiply(Fraction other) {
        int newNum = this.numerator * other.numerator;
        int newDen = this.denominator * other.denominator;
        return new Fraction(newNum, newDen);
    }

    public Fraction divide(Fraction other) {
        int newNum = this.numerator * other.denominator;
        int newDen = this.denominator * other.numerator;
        return new Fraction(newNum, newDen);
    }

    public void print() {
        System.out.print(numerator + "/" + denominator);
    }
}

//Задание 2.2.1