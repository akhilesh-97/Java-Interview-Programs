
import java.util.Scanner;

public class isPrime {
	

	
		
		    public static void main(String[] args) {
		        System.out.println("Try programiz.pro");
		        
		        System.out.println("Enter number to check prime:  ");
		        
		        Scanner sc = new Scanner(System.in);
		        int num = sc.nextInt();
		        
		        if(isPrime(num)){
		            
		            System.out.println("Primeeeeeeeee");
		        }
		        else{
		            System.out.println("Not Primeeeeeeeee");
		        }
		        
		    }
		    
		    public static boolean isPrime(int n){
		        
		        for(int i = 0; i<n/2; i++){
		            
		            if(i == 0){
		                return false;
		            }
		            else return true;
		        }
				return false;
		        
		    }
		    
		
		
		
	}


