public class Numeral extends Expression {

    private double value;

    public Numeral() {
    }

    public Numeral(double value) {
        this.value = value;
    }

    @Override
    public String toString() {
        if (value == (long) value) {
            return String.valueOf((long) value);
        }   else {
                return String.valueOf(value);
        }
    }

    @Override
    public double evaluate() {
        return value;
    }
}
