package block5.Calculator;

public class ExpressionParser {
    private String source;
    private int pos;

    public TripleExpression parse(String expression) throws ParsingException {
        source = expression;
        pos = 0;
        TripleExpression result = parseExpression();
        skipWhitespace();
        if (pos != source.length()) {
            throw error("неожидаемый символ '" + source.charAt(pos) + "'");
        }
        return result;
    }

    private TripleExpression parseExpression() throws ParsingException {
        TripleExpression result = parseTerm();
        while (true) {
            skipWhitespace();
            char c = peek();
            if (c == '+') {
                pos++;
                result = new Add(result, parseTerm());
            } else if (c == '-') {
                pos++;
                result = new Subtract(result, parseTerm());
            } else {
                return result;
            }
        }
    }

    private TripleExpression parseTerm() throws ParsingException {
        TripleExpression result = parseFactor();
        while (true) {
            skipWhitespace();
            char c = peek();
            if (c == '*') {
                pos++;
                result = new Multiply(result, parseFactor());
            } else if (c == '/') {
                pos++;
                result = new Divide(result, parseFactor());
            } else {
                return result;
            }
        }
    }

    private TripleExpression parseFactor() throws ParsingException {
        skipWhitespace();
        char c = peek();
        if (c == '-') {
            pos++;
            return new UnaryMinus(parseFactor());
        }
        if (c == '(') {
            pos++;
            TripleExpression result = parseExpression();
            skipWhitespace();
            if (peek() != ')') {
                throw error("ожидалась закрывающая скобка ')'");
            }
            pos++;
            return result;
        }
        if (Character.isDigit(c)) {
            return parseNumber();
        }
        if (Character.isLetter(c)) {
            return parseVariable();
        }
        throw error(peek() == '\0' ? "неожидаемый конец выражения"
                : "неожидаемый символ '" + c + "'");
    }

    private TripleExpression parseNumber() throws ParsingException {
        int start = pos;
        while (Character.isDigit(peek())) pos++;
        String number = source.substring(start, pos);
        try {
            long value = Long.parseLong(number);
            if (value != (int) value) {
                throw new ParsingException("константа " + number
                        + " не помещается в 32-битный знаковый тип (позиция " + (start + 1) + ")");
            }
            return new Const((int) value);
        } catch (NumberFormatException e) {
            throw new ParsingException("некорректная константа \"" + number
                    + "\" (позиция " + (start + 1) + ")");
        }
    }

    private TripleExpression parseVariable() throws ParsingException {
        int start = pos;
        while (Character.isLetter(peek())) pos++;
        String name = source.substring(start, pos);
        if (!name.equals("x") && !name.equals("y") && !name.equals("z")) {
            throw new ParsingException("неизвестная переменная \"" + name
                    + "\" (позиция " + (start + 1) + "), допустимы x, y, z");
        }
        return new Variable(name);
    }

    private char peek() {
        return pos < source.length() ? source.charAt(pos) : '\0';
    }

    private void skipWhitespace() {
        while (pos < source.length() && Character.isWhitespace(source.charAt(pos))) {
            pos++;
        }
    }

    private ParsingException error(String message) {
        return new ParsingException(message + " (позиция " + (pos + 1) + ")");
    }
}