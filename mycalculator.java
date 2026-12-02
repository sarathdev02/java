class Calculator {
    public double calculate(double a, double b, String operator) {
        switch (operator) {
            case "+":
                return a + b;
            case "-":
                return a - b;
            case "*":
                return a * b;
            case "/":
                if (b != 0) {
                    return a / b;
                } else {
                    return 0.0; // Division by zero guard
                }
            default:
                return 0.0;
        }
    }
}

public class mycalculator {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        System.out.println("Result: " + calc.calculate(10, 5, "+")); // Output: 15.0
        System.out.println("Result: " + calc.calculate(20, 4, "/")); // Output: 5.0
    }
}
