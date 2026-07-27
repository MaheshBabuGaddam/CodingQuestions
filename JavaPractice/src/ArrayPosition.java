
public class ArrayPosition {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		int[] arr = {1, 3, 3, 4, 5};
		int search = 3;
		boolean found = false;

		for (int num : arr) {
		    if (num == search) {
		        System.out.println("Found at index: " + num);
		        found = true;
		        break;
		    }
		}

		if (!found) {
		    System.out.println("Element not found");
		}
	}

}
