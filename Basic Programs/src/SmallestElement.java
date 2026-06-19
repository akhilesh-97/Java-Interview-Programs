
public class SmallestElement {
	public static void main(String args[]) {
		int[] array = new int[] {34,45,56,67,87,76565,231,1};
		int min = array[0];
		
		for(int i=0; i<array.length; i++) {
			if(array[i]<min) {
				min=array[i];
			}
			
		}
		
		System.out.println("smalleest number is: " +min);
	}

}
