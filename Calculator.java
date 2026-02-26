
public class Calculator {
	
	double addTwo(double n1, double n2) {
		double res = n1 + n2;
		return res;
	}
	
	double avgTwo(double n1, double n2) {
		double re = addTwo(n1, n2);
		double avg = re / 2;
		return avg;
		
	}
	
	double discnt(double n1, double n2) {
		double avg = avgTwo(n1, n2);
		double per = (5.0/100) * avg;
		double dis = avg - per;
		return dis;
		
	}

}
