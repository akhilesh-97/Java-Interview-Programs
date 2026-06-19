import java.util.Arrays;

public class Anagram {

	
	public static boolean anagram(char[] s1, char[] s2) {
		
		
		int n1 =s1.length;
		int n2 = s2.length;
		
		
		if(n1!= n2) {
			
			return false;
		}
		
		
		Arrays.sort(s1);
		Arrays.sort(s2);
		
		for(int i = 0; i<n1; i++) {
			
			if(s1[i] == s2[i]) {
				return true;
			}
			
		}
		
		
		
		
		return false;
					
	}
	
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		char s1[] = {'a', 's', 's', 'h','f','a'};
		char s2[] = {'a','a','s','s','h',};
		
		if(anagram(s1, s2))
				{
		System.out.println(" The strings are Anagram:");
		}
		else
			System.out.println("''''''''''helllll nooooooo fuck dat");
		
		
	}

}
