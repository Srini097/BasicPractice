package basicpractice;

public class primenumber {

	public static void main(String[] args) {
		int n = 1;
		String key="prime";
		if(n==0||n==1) {
			System.out.println("neither prime nor composite");
		}
		else {
			for(int i=2;i<=n/2;i++) {
				if(n%i==0) {
					key="composite";
				}
			}System.out.println("number is "+ key);
		}
	}

}
