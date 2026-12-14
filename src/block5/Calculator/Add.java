package block5.Calculator;

public class Add extends BinatyOperation {
    public Add(TripleExpression left, TripleExpression right) { super(left, right); }

    @Override
    protected double apply(double a, double b) throws OverflowException {
        double r = a + b;
        if (r != r) throw new OverflowException("overflow");
        return r;
    }
}
