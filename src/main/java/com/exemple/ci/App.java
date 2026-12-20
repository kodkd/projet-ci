package com.exemple.ci;

public class App {
    public int addition(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        System.out.println("Hello Jenkins CI : " + new App().addition(2, 3));
    }
}
