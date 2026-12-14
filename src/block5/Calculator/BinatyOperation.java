package block5.Calculator;

public abstract class BinatyOperation implements TripleExpression {
    protected final TripleExpression left;
    protected final TripleExpression right;

    protected BinatyOperation(TripleExpression left, TripleExpression right) {
        this.left = left;
        this.right = right;
    }

    protected abstract double apply(double a, double b) throws EvaluationException;

    @Override
    public double evaluate(double x, double y, double z) throws EvaluationException {
        return apply(left.evaluate(x, y, z), right.evaluate(x, y, z));
    }
}
