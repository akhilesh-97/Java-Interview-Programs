
public class InsertStringAt {

	public static String insertString(String OG, String INS, int index) {
		
		String newStr = new String();
		
		for(int i= 0; i < OG.length(); i++ )
		{
			newStr += OG.charAt(i);
		
		
		if(i == index) {
			
			newStr += INS;
			
			}
		}
		
		return(newStr);
	}
	
	public static void main(String args[]) {
		
	String OG = "Never Mind";
	String INS = "Forrrking ";
	int index = 5;
	
	System.out.println("After the string inserted: " + insertString(OG,INS,index));
	
	
	
	}
	
}
