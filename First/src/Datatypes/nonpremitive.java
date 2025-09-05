package Datatypes;

public class nonpremitive {

	public static void main(String[] args) {
		
		//Array collection of similar data types
		int []arr =new int[5];
		arr[0]=1;
		arr[1]=2;
		arr[2]=3;
		arr[3]=4;
		arr[4]=5;
		System.out.println(arr[1]);
       System.out.println(arr.length);//total length of array
       System.out.println("Third space :"+arr[2]);
       
       
       char[]letters=new char[3];
       letters[0]= 'a';
       letters[1]='b';
       System.out.println(letters[1]);
       
      // String
       int num=100;
       
     String  Number="100";
       
       String name= "sonali";
       System.out.println(name.length());
       System.out.println("number"+200+num);
       System.out.println(200+num+"number");
       
	}

}
