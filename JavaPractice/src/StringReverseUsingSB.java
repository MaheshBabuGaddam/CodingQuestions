import java.util.Scanner;

public class StringReverseUsingSB {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the string to reverse:");

		String input = sc.nextLine();

		StringBuffer sb = new StringBuffer(input);
		sb.append("World");
		sb.reverse();

		System.out.println("Reversed String is: " + sb);

		sc.close();
	}
}