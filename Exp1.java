import java.util.Scanner;

public class Exp1{
	public static void main(String[]args){
		//creat a scanner object to take input from the user 
		Scanner input = new Scanner(System.in);
		
		//ask the user to input the radius
		System.out.println("enter the radius of the circle:");
		double radius = input.nextDouble();

		//calculate the area of the circle
		Double area = Math.PI*radius*radius;

		//calculate the circumference of the circle
		Double circumference =2*Math.PI*radius;
        
        //Dispaly the results
        System.out.println("area of the circle :" + area);
        System.out.println("circumference of the circle: " + circumference);


        //close the scanner to prevent resource leak
        input.close();
    }
}

		