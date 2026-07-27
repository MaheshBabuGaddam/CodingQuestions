import java.util.Scanner;

public class Frequency {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// String str = "Mahesh Babu Gaddam";

		Scanner sc = new Scanner(System.in);
		System.out.println(" Enter the input string ");
		String str = sc.nextLine();

		for (int i = 0; i < str.length(); i++) {

			int count = 1;
			if (str.charAt(i) == ' ') {
				continue;
			}

			for (int j = i + 1; j < str.length(); j++) {

				if (str.charAt(i) == str.charAt(j)) {
					count++;
				}
			}

			boolean print = false;

			for (int k = 0; k < i; k++) {
				if (str.charAt(i) == str.charAt(k)) {
					print = true;
					break;
				}
			}

			if (!print && count > 1) {

				System.out.println(str.charAt(i) + "-->" + count);
			}
		}

	}

}
