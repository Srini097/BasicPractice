package basics;

import java.util.Scanner;

public class stringBasis1 {

	public static void main(String[] args) {
		  Scanner sc=new Scanner(System.in);
	        String A=sc.next();
	        String B=sc.next();
	        System.out.println(sum(A.length(),B.length())); 
	        
	        for(int i=0,j=0;i<A.length();i++){
	            while(j<B.length()){
	                if(A.charAt(i)<B.charAt(j)){
	                    System.out.println("No");
	                    break;
	                }
	                else if(A.charAt(i)>B.charAt(j)){
	                    System.out.println("Yes");
	                    break;
	                }
	                else{
	                    j++;
	                    break;  
	                }
	            }break;
	        }
       
	       third(A);
	       third(B);
	    }
	 public static void third(String a) {
		 
		 char c=(char)(a.charAt(0)-32);
		 String z="";
		 for(int i=1;i<a.length();i++) {
			  z = z+ a.charAt(i);			 	
		 }
		 System.out.print(c+z+ " ");
     }
	
	    public static int sum(int a,int b){
	        return a+b;
	    }
	}



