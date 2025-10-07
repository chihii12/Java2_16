
public class BmiApp {

	public static void main(String[] args) {
		BmiCalc calc = new BmiCalc();
		double bmi = calc.bmi(1.87,78.4);
		
		System.out.println(bmi);
		
		calc.lastJudge(bmi);
		
	}

}
