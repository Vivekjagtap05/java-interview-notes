package allform;
import java.util.Scanner;
public class uplow {

 public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the string ");
		String str=sc.nextLine();
		char s=str.charAt(0);
		if(s>='A' && s<='z') {
		 {
           s=(char)(s+ ('a'-'A'));
           }
          str=s+str.substring(1);
        }
        
        System.out.println(str);
			
	}

}

