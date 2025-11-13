package basics;

public class pallindrome {

	public static void main(String[] args) {
		int j=101; int rev=0;
		for(int i=j; i>0;i/=10 ) {
			rev=rev*10+(i%10);
		}System.out.println(rev);
		System.out.println(j==rev?"pallindrome":"not a pallindrome");
	}

}
