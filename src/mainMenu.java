
import java.util.Scanner;

public class mainMenu {

	public static String menuOptions() {
		return "\t 1) Item Maitence \n\t 2) Sell Items \n\t 3) Item Lookup \n\t 4) Display Business Status \n\t 5) Random Cookie Catastrophe \n\t 6) Quit Program";
	}
	
	
	public static void main(String[] args) {
		
		Scanner userInput = new Scanner(System.in);
		int userChoice;
		do {
			System.out.println(menuOptions());
			userChoice = userInput.nextInt();
			
			
			if(userChoice == 1) {
				System.out.print("option 1");
			}
			
			else if(userChoice == 2) {
				System.out.print("option 2");
			}
			
			else if(userChoice == 3) {
				System.out.print("option 3");
			}
			
			else if(userChoice == 4) {
				System.out.print("option 4");
			}
			
			else if(userChoice == 5) {
				System.out.print("option 5");
			}
		}while(userChoice != 6);

	}

}