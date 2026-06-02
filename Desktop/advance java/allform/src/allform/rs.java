package allform;

import java.util.Scanner;

public class rs {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str=sc.nextLine();

        String r= "";

        for (int i=str.length()-1;i>=0;i--) {
            r=r+str.charAt(i);
        }
       System.out.println("Reversed string" + r);
    }
}
