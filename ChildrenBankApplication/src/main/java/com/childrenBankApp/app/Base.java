package com.childrenBankApp.app;

public class Base {
    public static void display(){
        System.out.println("From base");
    }
}

class derived extends Base {
    public static void display(){
        System.out.println("From derived");
    }
}