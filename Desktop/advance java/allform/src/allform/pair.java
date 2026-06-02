package allform;

public class pair {

	public static void main(String[] args) {
		int a[]= {4,5,6,8,7,9,8,9};
		for(int i=0;i<a.length;i++) {
			{
				for(int j=i+1;j<a.length;j++)
				{
					if(a[i]%2==0 && a[j]%2==0) {
						
					
					if(a[i]+a[j]==20)
					{
						System.out.println("the po"+ a[i]+":"+a[j]);
					}
				}
				}
			}
		}
		

	}

}
