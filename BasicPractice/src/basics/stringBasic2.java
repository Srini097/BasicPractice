package basics;

import java.util.Scanner;

public class stringBasic2 {
public static void main(String[] args) {
	 Scanner in = new Scanner(System.in);
     String S = in.next();
     int start = in.nextInt();
     int end = in.nextInt();
     substring(S,start,end);
}

public static void substring(String s,int a, int b) {
	String n="";
	for(int i=0; i<s.length();i++) {
		if(a==i && b-1==i) {
			System.out.println(s.charAt(i));
		}
		else if(a==i) {
			for(int j=i;j<s.length();j++) {
				n+=s.charAt(j);
				if(j==b-1) {
					break;
				}
			}
		}//break;
	}System.out.println(n);
		
}
}
