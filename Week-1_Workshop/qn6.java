package workshop;
import java.util.Scanner;
public class qn6 {

	public static void main(String[] args) {
		Scanner input = new Scanner (System.in);
		
		System.out.println("Enter the temperature in Celcious  :");
		double celcious = input.nextDouble();
		
		double Fahrenheit = celcious * 9 / 5 +32 ;
		
		System.out.println("Showing the temperature in Feranite  -->"+(Fahrenheit));
		
		
		input.close();
	}

}
