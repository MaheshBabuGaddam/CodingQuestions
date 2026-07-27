
public class MaxMinNumberofArray {

	
	    public static void main(String[] args) {
	       
	       int [] array = {10,20,30,40,60,70};
	       
	       int min = array[0];
	       int max = array[0];
	       
	       for (int num : array){
	           if(num<min){
	               min=num;
	           }
	           if(num>max){
	               max=num;
	           }
	       }
	       
	       System.out.println("Print the min number value is "+min);
	        System.out.println("Print the max number value is "+max);
	    }
	    
}
	