package FlowControl;

//🔹 Example 3: Reverse a Number
public class WhileLoopExample3 {
     public static void main(String[] args) {
    	 int number = 1234;
    	 int reverse=0;
    	 
    	 while(number!=0) {
    		 reverse=reverse*10 + number%10;       //0*10=0,  1234%10=4 =>0+4=4
    		 number=number/10;                     //4*10=40, 123%10=3 =>40+3=43
    		                                       //43*10=430, 12%10=2=> 430+2=432
    		                                       //432*10=4320, 1%10=1=> 4320+1=4321
    	 }
    	 System.out.println("Reverse Number is: "+reverse);
     }
}
