
public class SecondLargestArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr = { 20, 30, 40, 50, 60, 70, 80, 90 };

		int largest = arr[0];
		int secondlargest = arr[0];

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > largest) {

				secondlargest = largest;
				largest = arr[i];
			}

			else if (arr[i] > secondlargest && arr[i] != largest) {
				secondlargest = arr[i];
			}
		}

		System.out.println("Second largest number is " + secondlargest);
	}

}
