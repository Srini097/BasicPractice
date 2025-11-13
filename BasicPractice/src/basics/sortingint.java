package basics;

public class sortingint {

	public static void main(String[] args) {
		int a[]= {2,4,5,1,2,3,9};
		System.out.println(a.length);
		for(int i=0; i<a.length;i++) {
			for(int j=0;j<a.length-i-1;j++) {
				if(a[j]>a[j+1]) {
				int temp = a[j];
				a[j]= a[j+1];
				a[j+1]= temp;}
			}
		}for(int b:a)
			System.out.print(b+" ");
	}

}
