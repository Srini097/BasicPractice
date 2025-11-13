package basics;

public class sortingStringInt {

	public static void main(String[] args) {
		String a[]= {"sri", "sai", "gai"};
		for(int i=0;i<a.length-1;i++) {
			for(int j=0; j<a.length-i-1;j++) {
				if(a[j].compareTo(a[j+1])>0) {
					String temp=a[j];
					a[j]=a[j+1];
					a[j+1]=temp;
				}
			}
		}for(String b: a) {
			System.out.print(b+" " );
		}
		
		
		int c[]= {9,3,4,2,1,0};
		for(int i=0;i<c.length-1;i++) {
			for(int j=0;j<c.length-i-1;j++) {
				if(c[j]>c[j+1]) {
					int temp = c[j];
					c[j]=c[j+1];
					c[j+1]=temp;
				}
			}
		}for(int d:c)
			System.out.print("\n"+ d+ " ");
	}

}
