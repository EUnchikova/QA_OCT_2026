package org.prog.session6.poly;

public class Android implements IPhone {
    @Override
    public void unlock() {

        System.out.println("Android unlock by fingerprint");

    }

    @Override
    public void call() {

        System.out.println("Android call");

    }
}
