import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class dupeStringRem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String[] arr = new String[] {"apple", "banana", "apple", "orange", "banana", "grape"};
        
		Set<String> uniqq = new HashSet<>();
		
		for (String str : arr) {
			uniqq.add(str);
		}
		
		System.out.println(uniqq);
		
		String[] uniqueArray = new String[uniqq.size()];
        int index = 0;
        
        // Add elements from the set to the new array
        for (String str : uniqq) {
            uniqueArray[index++] = str;
        }
        
        
        System.out.println(uniqueArray);
		/*
		String[] uniqArr = new String[uniqq.size()];
		
		int i =0;
		for(String s : uniqArr) {
			uniqArr[i++] = s;
		}
		System.out.println(Arrays.toString(uniqArr));
		*/
	}
		
}
