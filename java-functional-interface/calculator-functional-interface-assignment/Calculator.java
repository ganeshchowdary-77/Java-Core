package CalculatorApp;
public class Calculator {

    public int compute(int a, int b, ArithmeticOperation op){
        return op.perform(a, b);
    }
    
}
