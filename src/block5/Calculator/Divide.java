package block5.Calculator;

public class Divide extends BinatyOperation {
    public Divide(Expression left, Expression right) { super(left, right); }

    @Override
    protected double apply(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("division by zero");
        }
        return a / b;
    }
}
