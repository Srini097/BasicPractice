package basicpractice;

public class stringpallindrome {
public static void main(String[] args) {
	String a= "mam",c="";
//	String b[]=a.split("");
	
	for(int i=a.length()-1;i>=0;i--) {
		 c=c+a.charAt(i);
	}
	System.out.println(c);
	System.out.println(a);
	if(a==c)
		System.out.println("pallindrome");
	else
		System.out.println("not a pallindrome");
}
}
