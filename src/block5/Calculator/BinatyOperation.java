package block5.Calculator;

public abstract class BinatyOperation implements Expression {
    protected final Expression left;
    protected final Expression right;

    protected BinatyOperation(Expression left, Expression right) {
        this.left = left;
        this.right = right;
    }

    protected abstract double apply(double a, double b);

    @Override
    public double evaluate(double x) {
        return apply(left.evaluate(x), right.evaluate(x));
    }
}
