package FlowControl;

//🔹 Example 2: Sum of first 10 numbers
public class WhileLoopExample2 {

	public static void main(String[] args) {
		int number=1;
		int sum=0;
		
		while(number<=10) {
			sum+=number;
			number++;
		}
		System.out.println("Sum of first 10 digit number is: "+sum);
	}
}
