
public class DuolicateElements {
	public static void main(String args[]) {
		
		int[] arr = new int[] {1,2,3,3,2,4,5,5,6};
		
		dupess(arr);
		
		
		
	}
	public static int[] dupess(int[] arr ) {	
		
		
		for(int i=0;i<arr.length;i++) 
		{
			
			for(int j=i+1;j<arr.length;j++) 
			{
				if(arr[i] == arr[j]) 
				{
				System.out.println(arr[i]);
			
				}
			}	
		}
		return arr;
	}	
	
}
