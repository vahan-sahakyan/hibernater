package vahan.codes.hibernater.misc;

public class Multithreading {
    public static void main(String[] args) {
        for (int i = 0; i <= 3; i++) {
            MultithreadThing mt1 = new MultithreadThing(i);
            Thread t1 = new Thread(mt1);
            t1.start();
        }
        throw new RuntimeException();
    }
}
