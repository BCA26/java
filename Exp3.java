import java.util.Scanner;

public class Exp3{
	public static boolean isPrime (int num){
        if(num<=1){
            return false ;//0and 1are not prime numbers
        }
        for(int i=2;i<=Math.sqrt(num);i++){
            if(num%i==0){
                return false;//if division by any numbers other than 1 and itself,its not prime 
            }
        }
        return true;
    }

	public static void main(String[]args){ 
        //Ensure that theuser provides the corrent numbers of command -line arguments
        if(args.length!=1){
            System.out.println("please provide the value of N as a command line argument.");
            return;
        }

        int N =Integer.parseInt(args[0]);//parse the command line argument as  an integer  
        int count=0;//count of prime numbers found 
        int num=2; //string numbers to check for prime 

        System.out.println("First"+ N +" prime numbers are:");

        //loop to find the first numbers
        while(count<N){
            if(isPrime(num)){
                System.out.print(num+ " ");
                count++;//increment the prime count when a prime number is found 

            }
            num++;//Move to the next number to check
        }
    }
} 
		
		