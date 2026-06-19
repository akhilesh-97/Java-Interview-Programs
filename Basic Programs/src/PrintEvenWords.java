import java.util.Scanner;


public class PrintEvenWords {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s = "Enters them sentence: ";
		
		sent(s);
		
	}
	
	public static void sent(String word) {
		
		int i = 0;
		
		for(String t : word.split(" ") ) {
		
		if(t.length()%2 == 0) {
			System.out.println(t);
			i++;
		}
		
		}
		System.out.println("Count: " + i);
		
}
}
