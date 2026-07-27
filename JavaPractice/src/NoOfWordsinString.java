import java.util.Scanner;

public class NoOfWordsinString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the string by the user : ");
		String input = sc.nextLine();

		int count = 1;

		for (int i = 0; i < input.length() - 1; i++) {

			if ((input.charAt(i) == ' ') && (input.charAt(i + 1) != ' ')) {
				count++;
			}
		}

		System.out.println("No of words in a given string : " + count);
	}

}
