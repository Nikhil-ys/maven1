package org.example;

public class Main {
    public int add(int a, int b) {
        return a + b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public static void main(String[] args) {
        Main app = new Main();
        System.out.println("Hello, Azure DevOps!");
        System.out.println("5 + 3 = " + app.add(5, 3));
        System.out.println("5 * 3 = " + app.multiply(5, 3));
    }
}