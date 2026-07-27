import java.util.Scanner;

public class AmstrongNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//153 = 1*1*1 + 5*5*5 + 3*3*3 = 1+125+27 = 153 
		
		int num = 0, temp = num, sum = 0 ,digit =0;
		
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter the number");

		num = sc.nextInt();
		
		while (num!=0) {
			digit = num %10;    // get the last number 15.3 = 3 
			sum += digit*digit*digit;
		num =	num/10; // to mevoe the last number from thr num 153 then now num becomes 15
			
		}
		
		if(sum==temp) {
			System.out.println("Given number is Amstrong number");
		}else{
			System.out.println("Given number is not Amstrong number");
		}
	}

}
