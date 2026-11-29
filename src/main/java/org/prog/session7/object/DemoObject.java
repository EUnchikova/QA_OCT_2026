package org.prog.session7.object;

//TODO: Android and Apple phones:
//TODO: - add String color and String model
//TODO: - write equals and hash code that will check model and color
//TODO: * - do it using abstract class

public class DemoObject {

    public static void main(String[] args) {
    Android android1 = new Android();
    android1.color = "blue";
    android1.model = "Galaxy S24";
    Android android2 = new Android();
    android2.color = "blue";
    android2.model = "Galaxy S24";
    Apple apple1 = new Apple();
    apple1.color = "red";
    apple1.model = "iPhone 17";

        System.out.println("android1 equals android2:" + android1.equals(android2));
        System.out.println("android1 equals apple1:" + android1.equals(apple1));
    }
}
