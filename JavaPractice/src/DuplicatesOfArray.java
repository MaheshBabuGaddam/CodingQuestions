import java.util.LinkedHashSet;

public class DuplicatesOfArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		 int [] array = {3,5,5,6,3,8};
		 
		 LinkedHashSet <Integer> unique = new LinkedHashSet<>();
		 
		 for(int num: array) {
			 unique.add(num);
			  }
		 
		 System.out.println("Array after removing duplicates (Original Order):" + unique );
		 
		/* for (int num1 : unique) {
	            System.out.print(num1 + " ");
	        } */
	}
	
}
