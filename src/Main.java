import java.util.Scanner;
/*public class MainMenu
 * 
 * This class has all main menu options and submenu options
 * it prompts the user for the option and executes said option and functions
 * 
 * Created By: Michael Salama and Matthew Tian
 * Commented By: Michael Salama
 * Created for: Mr Di'Antonio
 * Class ICU 4U1
 * Filename: Cookie Assignment
 * 
 * Project Started on: October 25 2022
 * Project Finished on: November 10 2022
 */
public class Main {

	/*
	 * menuOptions 
	 * 
	 * returns string of all main menu options
	 */
	public static String menuOptions() {
		return "\t 1) Item Maitence \n\t 2) Sell Items \n\t 3) Item Lookup \n\t 4) Display Business Status \n\t 5) Random Cookie Catastrophe \n\t 6) Quit Program";
	}
	
	/*
	 * cookieCatastrophe 
	 * 
	 * variables:
		 *  totalLoss - double variable
			 randNum - integer variable
			 itemName - string variable
			 originalAmount - integer variable
			 amountLost  - integer variable
			 moneyLost  - double variable
			 totalMoneyLost - double variable
			 lossPerCookie - double variable
			 tempQuantity - integer variable
	 */
	public static double cookieCatastrophe(item [] avalibleItems) {
		double totalLoss = 0;
		int randNum;
		String itemName;
		int originalAmount;
		int amountLost;
		double moneyLost;
		double totalMoneyLost;
		double lossPerCookie = 0;
		int tempQuantity;
		totalMoneyLost=0;
		
		// calls randomBetween method from Utils to get a random number between 1-4
		randNum = (Utils.randomBetween (1,4));
		
		// 25% chance to get cookie catastrophe 
		if(randNum==4) {
			System.out.print("COOKIE CATASTROPHE OH NO THE COOKIESSS!");
			
			// loop to go through the available items
			for(int i=0; i<avalibleItems.length; i++) {
				// checks if name contains cookie
				if(avalibleItems[i].getName().contentEquals("cookie")) {
					// if yes gets item quantity
					originalAmount = avalibleItems[i].getQuantity();
					// checks if quantity is divisiable by 2
					if(originalAmount!=0) {
						
					if(originalAmount%2==0) 
						tempQuantity = originalAmount/2;
					else
						//if not adds 1 then divides
						tempQuantity = (originalAmount+1)/2;
					// sets new quantity fir item
					avalibleItems[i].setQuantity(tempQuantity);
					// adds to amount lost
					amountLost = originalAmount-tempQuantity;
					// gets price of cookie
					lossPerCookie = avalibleItems[i].getItemPrice()- avalibleItems[i].getItemCost();
					// calculates money lost
					moneyLost = lossPerCookie*amountLost;
					// total money lost
					totalMoneyLost+=moneyLost;
					
					}
					}
				else
					System.out.print("Nothing happened");
				// if cookie catastrophe does not happen prints nothing happened
			}
		}
		// returns total money lost
		return totalMoneyLost;
	}
	

	
	public static void main(String[] args) {
		
		
	
		Scanner userInput = new Scanner(System.in);
		int userChoice;
		int subChoice;
		item[] availableItems = null;
		do {
			subChoice = 0;
			userChoice = Utils.inputIntegerbetween(menuOptions(), 1, 6);
			Customer customer = new Customer();
			
			
			if(userChoice == 1) {
				itemMaintenance itemMaintenance = new itemMaintenance();
				// creates instance of itemMaintenace class
				do {
				System.out.print("option 1");
				subChoice = Utils.inputIntegerbetween("Welcome to Item Matentiance \n\t 1) Add New Food Item \n\t 2) Remove Food Item from Menu  \n\t 3) Update Inventory  \n\t 4) Return to Main Menu", 1, 4);
				// options for item maintenance subMenu
				if( subChoice == 1) {
					System.out.print("Please enter the item name you want to add to the menu: ");
					String itemName = userInput.nextLine();
					System.out.print("Please enter the item discription you want to add to the menu: ");
					String description = userInput.nextLine();
					System.out.print("Please enter the item id you want to add to the menu: ");
					String id = userInput.nextLine();
					int itemCost = Utils.inputIntegerLow("Please enter the cost of the item",0);
					int itemPrice = Utils.inputIntegerLow("Please enter the price of the item",0);
					int quantity = Utils.inputIntegerLow("Please enter the amount of this item you will have one this menu: ",0);
					itemMaintenance.addItem(itemName, description, quantity, itemCost, itemPrice,id);
				}
							
				else if(subChoice == 2) {
					System.out.print("What food item would you like to remove from menu");
					String itemName = userInput.nextLine();
					itemMaintenance.removeItem(itemName);
				}
				else if(subChoice == 3) {
					System.out.print("Update inventory");
					System.out.print("please enter object name");
					String name = userInput.nextLine();
					int quantity = Utils.inputIntegerLow("Please enter quantity of the item", 0);
					itemMaintenance.updateInventory(name, quantity);
				}
			
				
				}while(subChoice != 4);
			}
			
			else if(userChoice == 2) {
				
				do {
					// Menus for sell items subMenu
					System.out.print("option 2 Selected");
					subChoice = Utils.inputIntegerbetween("Welcome to the sell item menu \n\t 1) Add item to current order \n\t 2) Remove an item from current order \n\t 3) View current order \n\t 4) Clear current order \n\t 5) Cash out customer \n\t 6) Return to main menu",1,6);
				if( subChoice == 1) {
					System.out.print("Add item to order");
					System.out.print("please enter item you wish to purchase");
					String name = userInput.nextLine();
					item item = new item();
					double price = item.getItemPrice();
					customer.addItem(name, price);
					
					
				}
				else if( subChoice == 2) {
					System.out.print("Remove item from current order");
					System.out.print("please enter item you wish to remove");
					String name = userInput.nextLine();
					item item = new item();
					double price = item.getItemPrice();
					
					customer.removeItem(name, price);
					
				}
				else if( subChoice == 3) {
					System.out.print("View current order");
					customer.getRecipt();
					
				}
				else if( subChoice == 4) {
					System.out.print("Clear current order");
					customer.clearCurrentOrder();
				}
				else if( subChoice == 5) {
					System.out.print("Cash out customer");
					customer.cashOut();				}
					
					
				}while(subChoice !=6);
			}
			else if(userChoice == 3) {
				//menu for itemLookup subMenu
				System.out.print("option 3");
				do {
					System.out.print("option 2 Selected");
					subChoice = Utils.inputIntegerbetween("Welcome to the item lookup menu \n\t 1) Display all items in stock \n\t 2) Display a menu item by item ID or name \n\t 3) Display items that have a stock level of zero \n\t 4) Return to main menu",1,4);
				if( subChoice == 1) {
					System.out.print("Display all items in stock");
				}
				else if( subChoice == 2) {
					System.out.print("Display menu item by name or ID");
				}
				else if( subChoice == 3) {
					System.out.print("Display items that have a stock level of 0");
					itemMaintenance itemMaintenance = new itemMaintenance();
					itemMaintenance.zeroStockLevel(availableItems);
				}
	
				}while(subChoice !=4);
			}
			
			
			else if(userChoice == 4) {
				//menu for displayBusinessStatus subMenu
				System.out.print("option 4");
				System.out.print("Business Status: ");
				customer.displayBusinessStatus();
			}
			
			else if(userChoice == 5) {
				System.out.print("option 5");
				System.out.print("COOKIE CATASTROPHE SELECTED 1/4 CHANCE FOR COOKIE MONSTER TO EAT HALF THE COOKIES");
				System.out.print(" total loss:"+ cookieCatastrophe(availableItems));
			}
		}while(userChoice != 6);
		// if user selected to quit program
		
		System.out.print("Thank you for using the Cookie monster's cookie cart");

	}

}