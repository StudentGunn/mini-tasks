// Sky Gunn
// Class: CIS180
// Description: Create object Runningtotal and print our average the sum and the product while calculating and printing out each average sum and product using the system.out.println(); function. 

package Section1;

public class Mainclass {

	public static void main(String args[]) {
		RunningTotal app = new RunningTotal ();  // creates running total object
		app.getsNumberFromUser(); // gets numbers from user
		
		System.out.println("Average: " + app.getAverage());  // prints out average 
		System.out.println("Sum:     " + app.getSum());      // prints out sum
		System.out.println("Product: " + app.getProduct());  // prints out product
	}
		
}