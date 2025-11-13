package basicpractice;

public class integerpallindrome {

	public static void main(String[] args) {
		int a= 101,rev=0;
		for(int i=a;i>=1;i/=10) {
			rev=rev*10+i%10;
		}
		System.out.println(rev);
		if(a==rev)
			System.out.println("pallindrome");
		else
			System.out.println("not a pallindrome");
	}
}
