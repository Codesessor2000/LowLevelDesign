package org.example.OOPS.demopackage.utilityclasses;

public class PrivateClassExample {
    private String secret = "Hidden Message";
    private void display() {
        System.out.println(secret);
    }
    private void show() {
        display();
    }
}
