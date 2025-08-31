package com.devesh.concurrency;

public class ThreadExample1 {

    public static void test() {
        MyThread t = new MyThread();
        t.start();
    }

    public static class MyThread extends Thread{
        public void run(){
            System.out.println("new thead started");
        }
    }
}
