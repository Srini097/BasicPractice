package basics;

public class fibonacci {

	public static void main(String[] args) {
		int a=0,b=1,term=10,fib=0;
		System.out.print(a+" "+ b+ " ");
		for(int i=2;i<=term;i++) {
			fib=a+b;
			System.out.print(fib+" ");
			a=b;
			b=fib;
			
		}
	}

}
