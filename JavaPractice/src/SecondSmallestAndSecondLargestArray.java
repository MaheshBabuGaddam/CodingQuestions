
public class SecondSmallestAndSecondLargestArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] array = { 10, 40, 50, 20, 30, 60, 70 };

		int smallest = array[0];
		int scondsmallest = array[1];

		int largest = array[0];
		int scondlargest = array[1];

		for (int num : array) {
			if (num < smallest) {
				scondsmallest = smallest;
				smallest = num;
			} else if (num < scondsmallest && num != smallest) {
				scondsmallest = num;
			}

			
				if (num > largest) {
					scondlargest = largest;
					largest = num;
				} else if (num < scondlargest && num != largest) {
					scondlargest = num;
				}
			}
		

		System.out.println("Second smallest number is : " + scondsmallest);
		System.out.println("Second largest number is : " + scondlargest);
	}

}
