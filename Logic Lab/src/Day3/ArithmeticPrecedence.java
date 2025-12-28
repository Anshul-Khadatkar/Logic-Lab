//package Day3;
//
//public class ArithmeticPrecedence {
//
//    public static void main(String[] args) {
//
//        String expr = "12 + 3 * 4 - 5 / 2";
//
//        int result = evaluate(expr);
//        System.out.println("Result: " + result);
//    }
//
//    /*
//     * Evaluates an arithmetic expression containing + - * /
//     * Operator precedence: * / > + -
//     * Integer arithmetic only (division is truncated)
//     */
//    public static int evaluate(String expr) {
//
//        int[] numbers = new int[expr.length()];
//        char[] operators = new char[expr.length()];
//
//        int numTop = -1;
//        int opTop = -1;
//
//        // -------- TOKENIZATION & PARSING --------
//        for (int i = 0; i < expr.length(); i++) {
//
//            char ch = expr.charAt(i);
//
//            // Skip spaces
//            if (ch == ' ') {
//                continue;
//            }
//
//            // -------- NUMBER PARSING --------
//            if (Character.isDigit(ch)) {
//                String num = "";
//
//                while (i < expr.length() && Character.isDigit(expr.charAt(i))) {
//                    num += expr.charAt(i);
//                    i++;
//                }
//
//                numbers[++numTop] = Integer.parseInt(num);
//                i--; // adjust index after while
//            }
//
//            // -------- OPERATOR HANDLING --------
//            else if (isOperator(ch)) {
//
//                while (opTop >= 0 &&
//                       precedence(operators[opTop]) >= precedence(ch)) {
//
//                    numTop = applyOperation(numbers, operators, numTop, opTop);
//                    opTop--;
//                }
//
//                operators[++opTop] = ch;
//            }
//
//            // -------- INVALID INPUT --------
//            else {
//                System.out.println("Invalid character found: " + ch);
//                return 0;
//            }
//        }
//
//        // -------- FINAL EVALUATION --------
//        while (opTop >= 0) {
//            numTop = applyOperation(numbers, operators, numTop, opTop);
//            opTop--;
//        }
//
//        return numbers[numTop];
//    }
//
//    /*
//     * Applies operator on top two numbers
//     */
//    private static int applyOperation(int[] numbers, char[] operators,
//                                      int numTop, int opTop) {
//
//        if (numTop < 1) {
//            System.out.println("Invalid Expression");
//            System.exit(0);
//        }
//
//        int b = numbers[numTop--];
//        int a = numbers[numTop];
//        char op = operators[opTop];
//
//        switch (op) {
//            case '+':
//                numbers[numTop] = a + b;
//                break;
//            case '-':
//                numbers[numTop] = a - b;
//                break;
//            case '*':
//                numbers[numTop] = a * b;
//                break;
//            case '/':
//                if (b == 0) {
//                    System.out.println("Division by zero error");
//                    System.exit(0);
//                }
//                numbers[numTop] = a / b; // integer division
//                break;
//        }
//
//        return numTop;
//    }
//
//    /*
//     * Checks valid operator
//     */
//    private static boolean isOperator(char ch) {
//        return ch == '+' || ch == '-' || ch == '*' || ch == '/';
//    }
//
//    /*
//     * Returns operator precedence
//     */
//    private static int precedence(char op) {
//        if (op == '*' || op == '/') return 2;
//        if (op == '+' || op == '-') return 1;
//        return 0;
//    }
//}


//Above is gpt code need to do it myself