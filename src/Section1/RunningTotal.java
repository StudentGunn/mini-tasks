//Sky Gunn 
// Class: CIS180
// date: March/22/2021
//Description;  This code entails getting averages and number of products while getting the sums including using the scanner to ask the user to give information using postive numbers and not negative numbers and using the while loop to check the sum and total numbers entered while using the private static main void to return the sum product or average back into the code. 
package Section1;

import java.util.Scanner; // Scanner to ask user 


public class RunningTotal {

	private double product =1;                     	  	// howu much product
	private double sum=0;                            	//sum
	private int totalNumbersEntered=0;              	// Total numbers entered
	
	
	public void getsNumberFromUser() {
		Scanner in = new Scanner(System.in);
	
		System.out.println("Give me postive numbers:");
	
		double number =in.nextDouble();
		
		while(number>=0) {
			sum+=number;                					  // sum = sum+ number;
			totalNumbersEntered +=1;   						 // totalnumberEntered = totalnumbersEntered +1
			product*=number;
		
			number = in.nextDouble();
		}	
		
		in.close();
		
	}
	
	public double getAverage() { 		
	
		double Average = sum/totalNumbersEntered;            // average of the numbers/ dived by sum and numbers entered
		return Average;
	}
	
	public double getProduct() {                              //return product
		
		return product;
	}
		
	public double getSum() {						// return sum
		
		return sum;
	}

}
// look over fromating, line 23 fix brackets