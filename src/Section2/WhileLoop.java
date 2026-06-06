// SKy Gunn 
// Class: CIS180
// March,29,2021
// Description: How to understand while loop, using arrays and assigning numbers to columns without having to type each one indvuial, while figuring out how to use the int i to print out the next array [i] cacualting the sum of the numbers using the while loop.


package Section2;

public class WhileLoop {
	
	public static void main (String[] args) {
		
		int[] array = new int[50];
		
		int i = 0;	
		
		while(i < array.length) {
			
			array[i] = i*2;
			System.out.print(array[i] + " ");
			i++;
		}
	}

}