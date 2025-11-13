package basics;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class username {
public static void main(String[] args) {
	Scanner s= new Scanner(System.in);
	List<String> l= new ArrayList<>();
	int n=s.nextInt();
	for(int i=0;i<n;i++) {
		l.add(s.next());
	}System.out.println(l);
	
	String regex="^[a-zA-Z][a-zA-Z0-9_]*$";
	Pattern p= Pattern.compile(regex);
	for(String g:l) {
		System.out.println(g);
		Matcher mat = p.matcher(g);
		if(mat.matches())
			System.out.println(g + " valid");
		else
			System.out.println(g+ " invalid");
	}
	
}
}
