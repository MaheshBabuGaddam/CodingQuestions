import java.util.Scanner;

public class ArrayofIndex {

	public static void main(String[] args) {
		// TODO Auto-generated method stub	
				int [] arr = {1,3,3,5,5,6,6,8,8};
				int search ;
				boolean found = false;
				System.out.println("Enter the number to be search");
				Scanner sc = new Scanner(System.in);
				search = sc.nextInt();
			
				for(int i =1; i<arr.length; i++) {
					
					if(arr[i]==search) {
						System.err.println("Found at Index: "+ i);
						found = true;
					          }
					}
					
					if(!found){
					    System.out.println("Element not found at any index of input give by the user");
				}
			

		

	}

}
