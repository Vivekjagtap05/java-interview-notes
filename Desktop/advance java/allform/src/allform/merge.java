package allform;
import java.util.Scanner;
public class merge {
 
	public static void main(String[] args)
	  {
	     try (Scanner sc = new Scanner(System.in)) {
			System.out.print("Enter first string: ");
			 String str1 = sc.nextLine();

			 System.out.print("Enter second string: ");
			 String str2 = sc.nextLine();
			 String result="";
			    
			 for (int i=0;i<str1.length();i++) {
			     result = result+str1.charAt(i);
			    }
			    for (int j=0;j<str2.length();j++) {
			        result=result+str2.charAt(j);
			    }

			    System.out.println("Merged String"+result);
		 }
	    }
	}


