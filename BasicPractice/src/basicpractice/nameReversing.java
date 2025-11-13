package basicpractice;

public class nameReversing {

	public static void main(String[] args) {
		String s="srinivasa perumal";
		String a[]=s.split(" ");
		for(String b:a) {
			System.out.println(b);
			String rev="";
			for(int i=b.length()-1;i>=0;i--) {
				rev = rev + b.charAt(i);
			}System.out.println(rev);
		}
	}

}
