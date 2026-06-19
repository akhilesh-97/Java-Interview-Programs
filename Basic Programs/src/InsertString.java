
public class InsertString {
	
	
	public static String insert(String S, String Orgi, int index) {
		
		
		
		
		/*
		// Without substring 
		  
		String N = new String();
		for(int i = 0; i < Orgi.length(); i++) {
			
			
			N += Orgi.charAt(i);
			
			if(i == index) {
				N += S;
			}
		}
		if(index <0 || index > Orgi.length()) {
			System.out.println("Invalid Index");
			
		}
		//System.out.println(S);
		*/
		
		//with Substring
		if(index < 0 || index > Orgi.length()) {
			return ("invalid String");
		}
		String N = Orgi.substring(0, index) + S + Orgi.substring(index);
		
		
		return N;
		
		}
	
	
	public static void main(String[] args) {
		
		String Orgi = "Hello!!!! Guyssss";
		String S = " Morning";
		int index = 9;
		
		System.out.println("Original String is: " + Orgi);
		System.out.println("Insert String is: " + S );
		System.out.println("Index = " + index);
		
		System.out.println("Modified String is: " + insert(S, Orgi, index) );
		
	}
}
