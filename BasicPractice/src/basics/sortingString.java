package basics;

public class sortingString {

	public static void main(String[] args) {
		String s[]= {"sri", "hi", "bye", "bad"};
		for(int i=0;i<s.length;i++){
			for(int j=0;j<s.length-i-1;j++) {
				if(s[j].compareTo(s[j+1])>0) {
					String temp=s[j];
					s[j]=s[j+1];
					s[j+1]=temp;
				}
			}
		}
		for(String a:s)
		System.out.print(a+ " ");
		
	}

}
