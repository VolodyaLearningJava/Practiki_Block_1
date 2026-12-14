package block5.Calculator;

abstract class UnaryOperation implements TripleExpression {
    protected final TripleExpression operand;

    protected UnaryOperation(TripleExpression operand) {
        this.operand = operand;
    }

    // Предусловие: произвольный int.
    // Постусловие: результат унарной операции;
    // при переполнении — OverflowException.
    protected abstract double apply(double a) throws OverflowException;

    @Override
    public double evaluate(double x, double y, double z) throws EvaluationException {
        return apply(operand.evaluate(x, y, z));
    }
}