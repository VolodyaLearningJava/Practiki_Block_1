package block5.Calculator;

public class UnaryMinus extends UnaryOperation {
    public UnaryMinus(TripleExpression operand) { super(operand); }

    @Override
    public double apply(double a) throws OverflowException {
        if (a == Integer.MIN_VALUE) throw new OverflowException("overflow");
        return -a;
    }
}
