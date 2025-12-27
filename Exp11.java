//basavraj kotabagi                       // date:20/11/024
//multi threading progeram:

import java.io.*;
import java.lang.Thread;

class A extends Thread{
    public void run()
    {
        int i;
        for(i=0;i<=5;i++){
            if(i==1)yield();
            System.out.println("from thread A:i="+i);
        }
        System.out.println("exit from A");
    }
}
class B extends Thread{
    public void run()
    {
        for(int j=0;j<=5;j++){
            if(j==3)stop();
            System.out.println("from thread B:j="+j);
        }
        System.out.println("exit from B");
    }
}
class C extends Thread{
    public void run()
    {
        for(int k=0;k<=5;k++){
          
            System.out.println("from thread C:k="+k);
            if(k==1)
            try
            {
                sleep(100);
            }
            catch(Exception e)
            {

            }


        }
        System.out.println("exit from C");
    }
}
class Exp11{
    public static void main(String args[]){
        A threada=new A();
        B threadb=new B();
        C threadc=new C();

        System.out.println("Thread A start");
        threada.start();
        System.out.println("Thread B start");
        threadb.start();
        System.out.println("Thread B start");
        threadc.start();
    }
}