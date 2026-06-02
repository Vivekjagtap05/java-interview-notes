package allform;
import java.util.Scanner;
public class star {

	public static void main(String[] args) {
		
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();
        String result = "";
        for(int i=1;i<str.length();i++)
        {
        	char ch = str.charAt(i);
        	if (ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
        		result=result+'*';
        	}else {
        		ch = (char)(ch + 1);
                result =result +ch;
        	}
        } System.out.println("anser is"+result);
	}

}
