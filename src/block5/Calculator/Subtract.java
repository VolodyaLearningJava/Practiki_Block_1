package block5.Calculator;

public class Subtract extends BinatyOperation {
    public Subtract(Expression left, Expression right) { super(left, right); }

    @Override
    protected double apply(double a, double b) { return a - b; }
}
