public class ExpressionTest {

    /**
     * just a main function.
     */
    public static void main(String[] args) {
        Expression expression1 = new Numeral(10);
        Expression expression2 = new Square(expression1);
        Expression expression3 = new Addition(expression2, new Numeral(-3));
        Expression expression4 = new Multiplication(new Numeral(4), new Numeral(3));
        Expression expression5 = new Addition(expression3, expression4);
        Expression expression6 = new Square(expression5);
        System.out.println(expression6.evaluate());
    }
}
