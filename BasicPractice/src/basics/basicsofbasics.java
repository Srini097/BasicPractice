package basics;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class basicsofbasics {

		public static void main(String[] args){
		System.out.println("Welcome");
		List <Integer>a= new LinkedList<>();
		a.add(2);
		a.add(19);
		a.add(19);
		System.out.println(a);
		
		Set <Boolean> b= new HashSet<>();
		b.add(true);
		
		b.add(true);
		b.add(false); 
		System.out.println(b);
		
		Queue <Integer>c= new LinkedList<>();
		c.add(2);
		c.add(4);
		System.out.println(c);
		System.out.println(c.peek());
		System.out.println(c);
		System.out.println(c.poll());
		System.out.println(c);
		
		Map <Integer, String> d= new HashMap<>();
		d.put(1, "srini");
		d.put(2, "ajay");
		d.put(3, "ajay");
		System.out.println(d);
		
		
		}
		}
