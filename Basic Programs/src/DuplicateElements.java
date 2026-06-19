import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class DuplicateElements {
    public static void main(String args[]) {
        
        int[] arr = new int[] {1, 2, 3, 3, 2, 4, 5, 5, 6};
        
       
        int[] uniqueElements = removeDuplicates(arr);
        
        // Printing the array with unique elements
        System.out.println(Arrays.toString(uniqueElements));
    }
    
    // Method to remove duplicates and return unique elements
    public static int[] removeDuplicates(int[] arr) {
        // Use a set to store unique elements
        Set<Integer> uniqueSet = new HashSet<>();
        
        // Iterate through the array and add elements to the set
        for (int num : arr) {
            uniqueSet.add(num); // Adding to set automatically removes duplicates
        }
        
        // Convert the set back to an array
        int[] uniqueArray = new int[uniqueSet.size()];
        int index = 0;
        
        // Add elements from the set to the new array
        for (int num : uniqueSet) {
            uniqueArray[index++] = num;
        }
        
        return uniqueArray;
    }
}
