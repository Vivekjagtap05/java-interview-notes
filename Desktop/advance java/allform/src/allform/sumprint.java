package allform;

public class sumprint {

	public static void main(String[] args) {
		int[] arr= {1,2,3,4,5,6,7,8,9};
		int n=arr.length;
		for(int i=0;i<n;i++) {
			n=n-1;
			int sum= arr[i]+arr[n];
			System.out.println(sum);
		}

	}

}
