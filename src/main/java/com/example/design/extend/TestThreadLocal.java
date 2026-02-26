package com.example.design.extend;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import static org.bouncycastle.asn1.x500.style.RFC4519Style.o;

public class TestThreadLocal {


    public static void main(String[] args) throws NoSuchMethodException, InvocationTargetException, IllegalAccessException, InterruptedException {
        ThreadLocal<String> threadLocal = new ThreadLocal<>();
        Thread t=new Thread(()->{
            threadLocal.set("hello");
            try {
                Thread.sleep( 2000);
            } catch (InterruptedException e){
            }
            String s = threadLocal.get();
            System.out.println("inner thread get:"+ s);
        });
        t.setName("test-thread");
        t.start();
//        Method method = ThreadLocal.class.getDeclaredMethod( "get", Thread.class);
//        method.setAccessible(true);
//        Object o = method.invoke(threadLocal, t);
        String o = threadLocal.get();
        System.out.println("out thread get:"+ o);
        for(;;) {
//            o = method.invoke(threadLocal, t);
            o = threadLocal.get();
            if(o == null) {
                System.out.println("o is null");
                break;
            }
            System.out.println("out thread get:" + o);
            Thread.sleep(1000);
        }
    }
}
