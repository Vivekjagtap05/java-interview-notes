package allform;

public class she {

	public static void main(String[] args) {
		String str = "HE BAR A ";
		String res="";
		for(int i=0;i<str.length();i++)
		{
			if(str.charAt(i)=='H'&& str.charAt(i+1)=='E')
			{
				res=res+"SHE";
				i=i+1;
				
			}
			else {
				res=res+str.charAt(i);
			}
		}
		System.out.println("result" +res);
	}

}
