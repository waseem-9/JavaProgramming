package FlowControl;

import java.util.*;

//✅ Example 3: For-each with Collection (ArrayList)
public class ForEachEx3 {
	public static void main(String[] args) {
		ArrayList<String> fruits=new ArrayList<String>();
		fruits.add("apple");
		fruits.add("banana");
		fruits.add("Mango");
		fruits.add("Kiwi");
		fruits.add("Papaya");
		fruits.add("Avacado");
		
		for(String fruit:fruits) {
			System.out.println("I Like "+fruit);
		}
	}

}
