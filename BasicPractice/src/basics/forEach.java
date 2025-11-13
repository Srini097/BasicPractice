package basics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class forEach {

	public static void main(String[] args) {
		List <Integer> a= new ArrayList<>();
//		List<Integer>a= Arrays.asList(48,89);
		a.add(23);
		a.add(45);
		for(Integer b: a) {
			if(b==45) {
				System.out.println("is here");
				break;
			}
		}
		System.out.println(a);
		
		List<Integer>b= new ArrayList<>(Arrays.asList(48,89));
		b.set(1,23);
		b.add(2,3);
		System.out.println(b);
		
		Set <String> s= new HashSet<>();
		s.add("tha");
		s.add("aya");
		
		for(String c:s)
			System.out.println(c);
		
		Map<Integer, String> m= new HashMap<>();
	m.put(1,"srini");
	m.put(2, "ayo");
	for(Map.Entry<Integer, String>n :m.entrySet()) {
		System.out.println("key:"+ n.getKey()+","+"value :"+  n.getValue());
	}
	
	Map<Integer, String> mn= new HashMap<>();
	mn.put(1,"srini");
	mn.put(2,"hi");
	for(Map.Entry<Integer,String> nm: mn.entrySet()) {
		System.out.println(nm.getValue());
	}
	
	
	}

}
