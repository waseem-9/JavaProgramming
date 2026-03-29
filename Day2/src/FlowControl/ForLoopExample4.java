package FlowControl;

//✅ Example 4: Reverse a number using for
public class ForLoopExample4 {

	public static void main(String[] args) {
		int num=1234; 
		int reverse=0;
		
		for(; num!=0; num=num/10) {
			reverse=reverse*10 + num%10;
		}
		System.out.println("Reverse number is: "+reverse);
	}
}
