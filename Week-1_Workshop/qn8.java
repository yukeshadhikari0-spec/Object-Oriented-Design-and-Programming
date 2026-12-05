package workshop;
import java.util.Scanner;
public class qn8 {

	public static void main(String[] args) {
		
	Scanner input = new Scanner (System.in);
	System.out.println(" Enter the First Number  :");
	double a = input.nextDouble();
	
	
//	Scanner input = new Scanner (System.in);  This we have to write only once in the code when sharted but only in the working file. 
	System.out.println("Enter the second Number  :");
	double b = input.nextDouble();
	
	System.out.println("Addataion     -->"+(a+b));
	System.out.println("Substraction  -->"+(a-b));
	System.out.println("Mutliplication-->"+(a*b));
	System.out.println("Division      -->"+(a/b));
	
	input.close();
		
	}

}
