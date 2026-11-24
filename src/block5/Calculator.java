package block5;

import block4.BracketsParser;

public class Calculator<T extends Number> {
    public T calculate(String st, T x) {
        if (!BracketsParser.parseBracketsString(st)) {
            System.out.println("Incorrect brackets");
            return null;
        }

        return null;
    }

    private enum CalculatorOperators { OPEN_BRACKET('(', 0), ADD('+', 3), SUB('-', 3), MUL('*', 2), DIV('/', 2), POW('^', 1);
        private char character;
        private int priority;
        private CalculatorOperators(char c, int p) {
            this.character = c;
            this.priority = p;
        }
        public int getMaxPriority() {
            int mx = CalculatorOperators.values()[0].priority;
            for (int i=1; i < CalculatorOperators.values().length; i++) {
                if (CalculatorOperators.values()[i].priority > mx)
                    mx = CalculatorOperators.values()[i].priority;
            }
            return mx;
        }
    }
}
