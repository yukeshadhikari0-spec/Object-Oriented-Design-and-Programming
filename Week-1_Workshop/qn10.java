package workshop;
import java.util.Scanner;
public class qn10 {

	public static void main(String[] args) {
		Scanner input = new Scanner (System.in);
		
		System.out.println("Enter the Quantity of the item  :");
		double Quantity = input.nextDouble();
		
		System.out.println("Enter the Price of the Item  : ");
		double Price  = input.nextDouble();
		
		double totalCost = (Quantity * Price);
		
		System.out.println("The total Cost of the Item is  : "+(totalCost));
		
		input.close();

	}

}
