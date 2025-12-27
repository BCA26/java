import java.util.Scanner;

public class Exp2{
	public static void main(String[]args){
		//declare two string
		String str1 = "Hello";
        String str2 = "World";
		
		//1.concatenation (using '+' operator and concat method.
		String result = str1+ " "+str2;
		System.out.println("concatenation using '+':"+ result);

        String concatResult=str1.concat(" ").concat(str2);
        System.out.println("concatenation uing concat():"+concatResult);

		//2.comparison(using equals()and compareTo()).
		boolean isEqual = str1.equals(str2);
        System.out.println("Are the string equal?"+ isEqual);

        int comparison=str1.compareTo(str2);
        if (comparison==0){
            System.out.println("the string are lexologicaly equal.");
        
        }else if (comparison<0){
             System.out.println("the string are lexologicaly less than "+str2);
        }else
            System.out.println("the string are lexologicaly greater than "+str2);

		//3.string length.
        System.out.println("Length of str1:"+str1.length());
        System.out.println("Length of str2:"+str2.length());

		
        
        //4.substring extraction
        String subStr=result.substring(6,11);//extra "world"
        System.out.println("Extracted substring:"+subStr);
       
       
        //5.charecter access
        char firstchar=str1.charAt(0);
        System.out.println("first charecter of str1."+firstchar);

        //6.string to upper case()and lower case()
        System.out.println("Uppercase str1:"+str1.toUpperCase());
        System.out.println("Lowercase str1:"+str1.toLowerCase());

        //7.check if string contains a substring
        boolean contains = result.contains("World");
        System.out.println("does result.contains 'world' ?" +contains);

        //8.string replace
        String replacedStr = result.replace("world ","java");
        System.out.println("String after replace :"+replacedStr);
       
    }
}

		