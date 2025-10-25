
import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class TicTacToe {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        String [][] arr = {{"1","2","3"},{"4","5","6"},{"7","8","9"}};
        
        int ties =0;
        int xWins = 0;
        int oWins =0;
        
        while(true)	{
        // enter rounds
        System.out.println("How many rounds do you want to play? (1 Or 3)(-1 to exit) ");
        int rounds;
        
        try {
        	rounds = input.nextInt();
        	input.nextLine();
        }catch(InputMismatchException e) {
        	System.out.println("Error: Enter only an integer");
        	input.nextLine();
        	continue; // brings the user back to the rounds choice
        }
        	
        	
            if (rounds== 1) {
        		arr = new String [][] {{"1","2","3"},{"4","5","6"},{"7","8","9"}};
	        	printArray(arr);
	        	
		        while (true){
		            xChoice(arr, input);
		            
		            if (winCheck(arr, "x")){
		             printArray(arr);
		             break; }
		            
		            if(isTie(arr)) {
		            	printArray(arr);
		            	System.out.println("it's a tie");
		            	break;
		            }
	
		            oChoice(arr);
		           
		            if(winCheck(arr, "o")){
		            	printArray(arr);
		                break;}
		            
		            if(isTie(arr)) {
		            	printArray(arr);
		            	System.out.println("it's a tie");
		            	break;
		            }
		            
		            printArray(arr);
		        }
		
        	} else if (rounds == 3) {
     
        		ties =0;
                xWins = 0;
                oWins =0;
                
        		for (int i =1 ; i<4; i++) {
        			System.out.println("Round: "+ i + " X wins: " +xWins + " O wins: "+ oWins + " Ties: " + ties);
        			
        			arr = new String [][] {{"1","2","3"},{"4","5","6"},{"7","8","9"}};
    	        	printArray(arr);
        			
    		        while (true){   		     
    		            xChoice(arr, input);
    		            if (winCheck(arr, "x")){
    		             printArray(arr);
    		             xWins++;
    		             break; }
    	
    		            if(isTie(arr)) {
    		            	printArray(arr);
    		            	System.out.println("it's a tie");
    		            	ties++;
    		            	break;
    		            }
    		            
    		            oChoice(arr);
    		            
    		            if(winCheck(arr, "o")){
    		            	printArray(arr);
    		                oWins++;
    		                break;}
    		            
    		            if(isTie(arr)) {
    		            	printArray(arr);
    		            	System.out.println("it's a tie");
    		            	ties++;
    		            	break;
    		            }
    		            
    		            printArray(arr);
    		        }
    		        
        		} // the 3 rounds loop end
        		
        		if (xWins > oWins) {
		        	System.out.println("X) is the overall winner!" );
		        	
		        } else if ( oWins > xWins ) {
		        	System.out.println("O) is the overall winner!" );
		        	
		        }  else {
		        	System.out.println("It's an overall tie! " );
		        }
        		
        	} else if (rounds == -1){
        		System.out.println("Program ended");
        		break;
        		
        	} else {
        		System.out.println("Please enter a valid number");
        	}
        
        }
       
    }

    public static void xChoice (String arr[][], Scanner input){
        boolean flag = false;

        while(!flag){
            System.out.print("Choose a spot from 1-9: ");
            String choice = input.nextLine().replace(" ","");

            for (int i = 0; i<arr.length; i++){
                for (int j =0; j<arr.length; j++){
                    if(arr[i][j].equals(choice)){
                        arr[i][j] = "x";
                        flag = true;
                        break;
                    }
                }
                // breaks from the second loop
                if(flag){
                    break;
                }
            }
            //did not find an available spot
            if (!flag){
                System.out.println("Spot taken, try again");
            }
        }


    }
    public static void oChoice (String arr[][]) {
        Random random = new Random();
        boolean flag = false; //

        while (!flag){
            int row = random.nextInt(3);
            int column = random.nextInt(3);

            if (!arr[row][column].equalsIgnoreCase("x") && !arr[row][column].equalsIgnoreCase("o")){
                arr[row][column] = "o";
                flag = true;
            }
        }
    }

    public static boolean winCheck (String arr[][], String p) {
    

        for (int i = 0; i < 3; i++) {
            // checking rows
            if (arr[i][0].equalsIgnoreCase(p) && arr[i][1].equalsIgnoreCase(p) && arr[i][2].equalsIgnoreCase(p)) {
                System.out.println(p + " is the Winner");
                return true;
            }
            //checking columns
            if (arr[0][i].equalsIgnoreCase(p) && arr[1][i].equalsIgnoreCase(p) && arr[2][i].equalsIgnoreCase(p)) {
                System.out.println(p + " is the Winner");
                return true;
            }
        }

        // diagonal top left to bottom right
        if (arr[0][0].equalsIgnoreCase(p) && arr[1][1].equalsIgnoreCase(p) && arr[2][2].equalsIgnoreCase(p)) {
            System.out.println(p + " is the Winner");
            return true;
        }
        // diagonal bottom left to top right
        if (arr[2][0].equalsIgnoreCase(p) && arr[1][1].equalsIgnoreCase(p) && arr[0][2].equalsIgnoreCase(p)) {
            System.out.println(p + " is the Winner");
            return true;
        }

     
        return false;
    }

    public static boolean isTie(String arr[][]) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                if (!arr[i][j].equalsIgnoreCase("x")&&!arr[i][j].equalsIgnoreCase("o")){
                 return false; // there is still a spot
                }
            }
        }
        return true; // tie 
    }
    public static void printArray (String  arr[][]) {
        System.out.println(arr[0][0] + " | " +arr[0][1] +" | "+arr[0][2]);
        System.out.println("--|---|--");
        System.out.println(arr[1][0] + " | " +arr[1][1] +" | "+arr[1][2]);
        System.out.println("--|---|--");
        System.out.println(arr[2][0] + " | " +arr[2][1] +" | "+arr[2][2]);
    }
}

