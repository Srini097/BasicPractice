package basics;

public class StringMethods {

	public static void main(String[] args) {
		String a="srini";
		String b="SIVA";
		String c="   hi  ";
		String d="";
		String e="srinivasa perumal";
		System.out.println(b.toLowerCase() );//SRINI
		System.out.println(a.toUpperCase());//siva
		System.out.println(c.trim());//hi
		System.out.println(a.concat(b));//sriniSIVA
		System.out.println(c.length());//7
		System.out.println(c.isBlank());//false
		System.out.println(d.isEmpty());//true
		System.out.println(b.indexOf('V'));//2
		System.out.println(a.charAt(0));//s
		System.out.println(a.replace('i', ' '));//sr n
		System.out.println(e.substring(10));//perumal
		System.out.println(e.substring(0,8));//srinivas
	}

}
