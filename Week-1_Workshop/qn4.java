package workshop;

public class qn4 {

	public static void main(String[] args) {
		int a = 20 ;
		int b = 30 ;
		int c = 40 ;
		
		double s = (a+b+c)/2 ;
		
		double Area = Math.sqrt(s*(s - a) * (s - b) * (s - c ));

		
		System.out.println("Semi-Peremeter   -----> " +(s));
		System.out.println("Area of Triangle -----> " +(Area));
	}

}
