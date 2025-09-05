package Datatypes;

public class Casting {

	public static void main(String[] args) {
		
		//narrowing explicit type casting
		double d = 12.45;
		System.out.println(d);
		int i = (int)d;
		System.out.println(i);
		//larger to smaller data lost
       
		//widening implicit casting
		
		int age = 30;
		System.out.println(age);
		double d1=age;
		System.out.println(d1);
	}

}
