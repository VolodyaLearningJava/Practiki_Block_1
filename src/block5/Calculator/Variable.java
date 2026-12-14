package block5.Calculator;

public class Variable implements TripleExpression {
    private final String name;

    public Variable(String name) {
        this.name = name;
    }

    @Override
    public double evaluate(double x, double y, double z) throws EvaluationException {
        switch (name) {
            case "x": return x;
            case "y": return y;
            case "z": return z;
            default: throw new AssertionError("неизвестная переменная: " + name);
        }
    }
}
