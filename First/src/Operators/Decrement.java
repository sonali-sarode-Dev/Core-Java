package Operators;

public class Decrement {

	public static void main(String[] args) {
		// pre and post decrement
		
		int age = 10;
		age--;  //post  =>9
		--age;  //Pre decrement=> 8
		System.out.println(age+(--age)+(age--)+age);
                  // 8+7+7+6   
		
		int sum = 5;
		sum++;
		sum--;
		--sum; //4
		System.out.println(sum);
	 	//  System.out.println(sum+(--sum)+(++sum)+(sum++)+sum);
	 	  //4+3+4+4+5 
System.out.println(sum+(sum--)-(sum++)+(++sum)-sum);
              //4+4-3+5-5
	}

}
