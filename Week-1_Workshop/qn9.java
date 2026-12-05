package workshop;
import java.util.Scanner;
public class qn9 {

	public static void main(String[] args) {
	
		double pie =3.14;
		
		Scanner input = new Scanner (System.in);
		System.out.println("Enter the radioius of the circle  :");
		double Radious = input.nextDouble();
		
		double Area= (pie * Radious * Radious);
		
		System.out.println("The area of Circle  :"+(Area));
		
		input.close();
		
		
	}

}
