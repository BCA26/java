import java.util.Scanner;
import java.util.Arrays;


public class Exp5{
	
	public static void main(String[] args){ 
        
        Scanner scanner=new Scanner(System.in);

        
      
      System.out.println("Enter the numbers of elements (N):");
            int  N=scanner.nextInt();

        int[] numbers= new int[N];
         System.out.println("Enter "+ N +"numbers");
             for(int i=0;i<N;i++){
                numbers[i]=scanner.nextInt();
             }
         Arrays.sort(numbers);

        System.out.println("stored number");
         for (int num:numbers){
            System.out.println(num+ " ");
          }
          System.out.println();
      } 
}		
		