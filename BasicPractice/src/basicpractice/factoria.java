package basicpractice;

public class factoria {

	public static void main(String[] args) {
		int a=3,fact=1;
		
		for(int i=a;i>1;i--) {
			fact*=i;
		}
		System.out.println("factorial of "+ a+ ": "+ fact);
	}

}
