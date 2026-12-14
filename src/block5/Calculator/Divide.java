package block5.Calculator;

public class Divide extends BinatyOperation {
    public Divide(TripleExpression left, TripleExpression right) { super(left, right); }

    @Override
    protected double apply(double a, double b) throws EvaluationException {
        if (b == 0) throw new DivisionByZeroException();
        if (a == Double.MIN_VALUE && b == -1) throw new OverflowException("overflow");
        return a / b;
    }
}
