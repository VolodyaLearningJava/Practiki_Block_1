package block5.Calculator;

public class Multiply extends BinatyOperation {
    public Multiply(Expression left, Expression right) { super(left, right); }

    @Override
    protected double apply(double a, double b) { return a * b; }
}
