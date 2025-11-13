package basics;

import java.util.Scanner;

public class reverseString {

	public static void main(String[] args) {
		Scanner s= new Scanner(System.in);
		String A=s.next();
		String B="";
		for(int i=A.length()-1;i>=0;i--) {
			B=B+ A.charAt(i);	
		}
		if(A.equals(B)) {
			System.out.println("yes");
		}
		else {
			System.out.println("NO");
		}
	}

}
