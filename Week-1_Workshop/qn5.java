package workshop;
import java.util.Scanner; 
public class qn5 {

	public static void main(String[] args) {
		Scanner input = new Scanner (System.in);
		
		System.out.println("Enter the Lenght of the side :");
		double side = input.nextDouble();
		
		double area = side * side ;
		
		System.out.println("The are of square =  "+(area));
		
		input.close();

	}

}




