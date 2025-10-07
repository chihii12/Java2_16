
public class BmiCalc {
	double bmi(double height, double weight) {
		return weight / (height * height);
	}
	
	void lastJudge(double bmii) {
		if(bmii <= 18.5) {
			System.out.println("やせ型");
		}else if(bmii <= 25){
			System.out.println("普通");
		}else {
			System.out.println("肥満");
		}
			
	}
	
}
