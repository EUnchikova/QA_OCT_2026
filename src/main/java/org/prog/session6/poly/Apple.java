package org.prog.session6.poly;

public class Apple implements IPhone {
    @Override
    public void unlock() {
        System.out.println("Apple unlocked with faceID");

    }

    @Override
    public void call() {
        System.out.println("Apple call");

    }
}
