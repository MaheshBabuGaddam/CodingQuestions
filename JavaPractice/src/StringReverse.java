import java.util.Scanner;

public class StringReverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
          
		char ch ; String nstr ="" ; String input; 
		
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter the string word to reverse");
		
		input = sc.nextLine();
		
		for(int i =0; i<input.length();i++) {
			 ch =  input.charAt(i);
			   nstr = ch+nstr;
		}
		System.out.println("Reversed String is "+ nstr);
	}

}
