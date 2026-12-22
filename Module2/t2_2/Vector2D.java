package t2_2;

import java.util.Locale;

public class Vector2D {
    public double vX;
    public double vY;

    public static int count = 0;

    public Vector2D() {
        vX = 1;
        vY = 1;
        count++;
    }

    public Vector2D(double vX, double vY) {
        this.vX = vX;
        this.vY = vY;
        count++;
    }

    public Vector2D(Vector2D other) {
        this.vX = other.vX;
        this.vY = other.vY;
        count++;
    }

    public void print() {
        System.out.println(String.format(Locale.US, "(%.2f, %.2f)", vX, vY));
    }

    public double length() {
        return Math.sqrt(vX * vX + vY * vY);
    }

    public void add(Vector2D v) {
        this.vX += v.vX;
        this.vY += v.vY;
    }

    public void sub(Vector2D v) {
        this.vX -= v.vX;
        this.vY -= v.vY;
    }

    public void scale(double scaleFactor) {
        this.vX *= scaleFactor;
        this.vY *= scaleFactor;
    }

    public void normalized() {
        double len = length();
        if(len != 0) {
            this.vX /= len;
            this.vY /= len;
        }
    }

    public double dotProduct(Vector2D v) {
        return this.vX * v.vX + this.vY * v.vY;
    }
}
//Тест 2.2 Задание "Vector2D" из 3 частей. В этом файле код взят из последнего (третьего) номера задания 2.2.2 Vector2D