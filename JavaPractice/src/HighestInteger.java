
public class HighestInteger {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int [] array = {10,15,20,24,35};
		
		int min = array[0];
		int max = array[1];
		
		for(int num : array) {
			
			if(num>max) {
			max	= num;
			}
			if(num<min) {
				min	= num;
				}
			
		}
		System.out.println("Highest number is "+max);
		System.out.println("minimum number is "+min);
	
	}

}
