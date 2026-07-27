
public class ThirdLargestArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

               int [] arr = {20,30,40,50,60,70,90};
				
				int largest = arr[0];
				int secondlargest = arr[0];
				int thirdlargest = arr[0];
				
				for(int i =0; i<arr.length;i++) {
					if(arr[i]>largest) {
						thirdlargest = secondlargest;
						secondlargest= largest;
						
						largest = arr[i];
					}
				
				else if (arr[i]>secondlargest && arr[i]!=largest ){
					thirdlargest = secondlargest;
					   secondlargest = arr[i];
				      }	
				else if( arr[i]>thirdlargest && arr[i]!=secondlargest && arr[i]!=largest) {
					thirdlargest = arr[i];
				}
				
				
			}
				System.out.println("third largest number is "+ thirdlargest);
	}
	
}

