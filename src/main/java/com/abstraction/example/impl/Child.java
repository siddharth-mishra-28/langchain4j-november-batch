package com.abstraction.example.impl;

public class Child extends Parent{

    public static void main(String[] args) {
        Parent p = new Child();
        Parent p1 = new Parent();
//        Child c = new Parent(); // Child class cannot instantiate a parent class
    }
}
