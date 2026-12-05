package workshop;
import java.util.Scanner;
public class qn7 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter the Principal  :");
		double P = input.nextDouble();
		
		System.out.println("Enter the Rate  :");
		double R = input.nextDouble();
		
		System.out.println("Enter the Time  :");
		double T = input.nextDouble();
		
		double SI = (P * T * R) / 100;
		
		System.out.println("The Simple Interest is -->"+(SI));
		
		input.close();
	}

}
