package block5.Calculator;

public class Const implements TripleExpression {
    private final double value;

    public Const(double value) { this.value = value; }

    @Override
    public double evaluate(double x, double y, double z) throws EvaluationException {
        return value;
    }
}
