
public class ReverseWordsInString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		String str = "Java is a programming language ";
		
		// 1. split between the each word/space
		//2. reverse the string using string Buffer or string Builder
		//3. Iterate through the gievn string and add that to the one variable.  
		// the append() method of StringBuilder class is used to add data to the end of an existing StringBuilder object.
		
		String [] words = str.split(" ");
		StringBuilder sb = new StringBuilder();
		
		for(int i=words.length-1; i>=0;i--) {
			
			sb.append(words[i]);
			
			// Capitalize first letter
         /*   String word = words[i];

            word = word.substring(0, 1).toUpperCase()
                    + word.substring(1).toLowerCase();

			sb.append(word); */
			
			if(i>0) {
				sb.append(" ");
			}
		}
		
		System.out.println(sb);
	}

}
