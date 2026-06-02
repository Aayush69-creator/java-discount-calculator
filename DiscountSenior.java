import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		boolean isStudent;
		boolean isSenior;
		double price = 9.99;
		
		System.out.print("Are you a student? (true/false)  ");
		isStudent = scanner.nextBoolean();
		
		System.out.print("Are you a senior? (true/false)   ");
		isSenior = scanner.nextBoolean();
		
		if(isStudent) {
		    if(isSenior){
		        
		        price = price * 0.7;
		        
		        System.out.printf("You get 20%% Senior and 10%% Student discount!!   %.1f \n", price);
		        
		       
		        
		    }
		    else {
		        
		         price = price * 0.9;
		        System.out.printf("You get 10%% Student's discount   %.1f \n",  price);
		    }
		    
            
		       
		    }
		    else{
		            System.out.print("No discount applied!  \n" );
		        
        
		    
		}
		
		
		System.out.printf("Your total is %.1f", price );
		    
		    
		
		
	}
}