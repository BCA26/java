//foctorial of given numbers:
//basavaraj kotabagi


import java.util.Scanner;

public class Exp4{
	

	public static void main(String[]args){ 
        //check if command line argument provied 
        if(args.length!=1){
            System.out.println("please provide the value of N as a command line argument.");
            return;
        }
       //Read N from command line
       int N=0;
       try{
        N=Integer.parseInt(args[0]);
       }catch(NumberFormatException e){
       
        System.out.println("plese proide integer value");
        return;
       }

        //calculate and print foctorial from 1 to N
        for(int i=1;i<=N;i++){
            System.out.println("foctorial of"+i+"is "+foctorial(i));
        }
    }
          //method to calculate factorial
         public static long foctorial(int num){  
            long fact=1;
            for (int i=2;i<=num;i++){
                fact*=i;
    }
    return fact;
} 
}		
		