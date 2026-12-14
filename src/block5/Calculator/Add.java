package block5.Calculator;

public class Add extends BinatyOperation {
    public Add(Expression left, Expression right) { super(left, right); }

    @Override
    protected double apply(double a, double b) { return a + b; }
}
