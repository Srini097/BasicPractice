package basicpractice;

public class intsorting {

	public static void main(String[] args) {
int a[]= {2,1,0,7,6,9};
for(int i=0;i<a.length;i++) {
	for(int j=0;j<a.length-1;j++) {
		if(a[j]>a[j+1]) {
			int temp =a[j];
			a[j]=a[j+1];
			a[j+1]=temp;
		}
	} 
}for(int b:a)
	System.out.println(b);
	}

}
