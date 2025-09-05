package Operators;

public class Increment {

	public static void main(String[] args) {
		int age = 10;
		age++;  //11
		++age;  //12
		System.out.println(age+(age++)+(++age)+age);
                      //12+14+14
	}

}
