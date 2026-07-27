import java.util.*;

public class DuplicatesCharString {
	
	public static void main(String[] args) {
		
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the duplicate string ");
		String input = sc.nextLine();
		String [] Unique = input.split(" ");
		
		LinkedHashSet <String> set = new LinkedHashSet<>();
		
		for(String res: Unique) {
			set.add(res);
		}
		System.out.println("Unique string was " + set);

		
		System.out.println("Unique string was " +  String.join(" ", set));
	}
}