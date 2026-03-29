package FlowControl;

//Example 6: Leap Year Check
//Leap Year Rules
//A year is a leap year if:
//Divisible by 4 → (e.g., 2024 ÷ 4 = 506 → leap year)
//But not divisible by 100 → (e.g., 1900 ÷ 100 = 19 → not a leap year)
// Unless also divisible by 400 → (e.g., 2000 ÷ 400 = 5 → leap year)


public class IfElseExample6 {
	public static void main(String[] args) {
		int year=2024;
		if((year%4==0 && year%100 !=0) || (year%400==0)) {
			System.out.println(year+ ", Leap year");
		}else {
			System.out.println(year+ ", Not a Leap year");
		}
	}

}
