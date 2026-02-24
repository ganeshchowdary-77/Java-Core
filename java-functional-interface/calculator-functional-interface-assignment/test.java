package CalculatorApp;
public class test {
    public static void main(String[] args) {
        ArithmeticOperation add = new ArithmeticOperation() {
            @Override
            public int perform(int a, int b) {
                return a+b;
            }
        };

        System.out.println(add.perform(20, 34));

        ArithmeticOperation sub = (a, b) -> a - b ;
        System.out.println(sub.perform(50, 24));

        Calculator calci = new Calculator();

        //functional programming is passing function as a argument in function.
        System.out.println(calci.compute(25, 21, (a, b) -> a*b));
    }
}
