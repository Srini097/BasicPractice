package basics;

public class primeNumbers {

	public static void main(String[] args) {
		int a=11;String key = "prime";
		if(a==0 || a==1)
			System.out.println("neither prime nor composite");
		else {
		for(int i=2;i<=a/2;i++) {
			if(a%i==0) {
				key="composite";
			}
		}System.out.println("number is : "+key);
		}
	}

}
