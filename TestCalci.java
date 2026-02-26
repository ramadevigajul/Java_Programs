
public class TestCalci {
	public static void main(String[] args) {
		
		Calculator c1 = new Calculator();
		
		double res = c1.addTwo(10, 20);
		System.out.println("Addition of two numbers is: " + res);
		
		double avg = c1.avgTwo(10, 20);
		System.out.println("Average of two numbers is : " + avg);
		
		double dis = c1.discnt(10, 20);
		System.out.println("Discount is : " + dis);
		
		
		

	}
}
