import java.util.Scanner;

public class Solution {

    private int numerator;
    private int denominator;

    /**
     * cac ham get, set.
     */
    public int getNumerator() {
        return numerator;
    }

    public int getDenominator() {
        return denominator;
    }

    public void setNumerator(int numerator) {
        this.numerator = numerator;
    }

    /**
     * ham set mau so.
     */
    public void setDenominator(int denominator) {
        if (denominator == 0) {
            return;
        }
        this.denominator = denominator;
    }

    /**
     * constructor 1.
     */
    public Solution(int numerator, int denominator) {
        this.numerator = numerator;
        if (denominator == 0) {
            this.denominator = 1;
        } else {
            this.denominator = denominator;
        }
    }

    /**
     * ham reduce.
     */
    public Solution reduce() {
        int x = Math.abs(numerator);
        int y = Math.abs(denominator);
        while (y != 0) {
            int tmp = x % y;
            x = y;
            y = tmp;
        }
        numerator /= x;
        denominator /= x;
        if (denominator < 0) {
            numerator = -numerator;
            denominator = -denominator;
        }
        return this;
    }

    /**
     * ham cong 2 phan so.
     */
    public Solution add(Solution f) {
        numerator = numerator * f.denominator + f.numerator * denominator;
        denominator = denominator * f.denominator;
        return reduce();
    }

    /**
     * ham tru 2 phan so.
     */
    public Solution subtract(Solution f) {
        numerator = numerator * f.denominator - f.numerator * denominator;
        denominator = denominator * f.denominator;
        return reduce();
    }

    /**
     * ham nhan 2 phan so.
     */
    public Solution multiply(Solution f) {
        numerator *= f.numerator;
        denominator *= f.denominator;
        return reduce();
    }

    /**
     * ham chia 2 phan so.
     */
    public Solution divide(Solution f) {
        if (f.numerator == 0) {
            return this;
        }
        numerator *= f.denominator;
        denominator *= f.numerator;
        return reduce();
    }

    /**
     * ham so sanh 2 phan so.
     */
    public boolean equals(Object obj) {
        if (obj instanceof Solution) {
            Solution other = (Solution) obj;
            return numerator * other.denominator - other.numerator * denominator == 0;
        }
        return false;
    }
}
