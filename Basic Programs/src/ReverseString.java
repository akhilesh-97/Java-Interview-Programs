import java.util.Scanner;

public class ReverseString {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter string");
		
		String su = sc.nextLine();
		
		
		for(int i = su.length();i>0;i--) {
			
			System.out.print(su.charAt(i-1));
			
		}
		sc.close();

	}

}
