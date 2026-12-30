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
			System.out.println("COOKIE CATASTROPHE OH NO THE COOKIESSS!");
			
			// loop to go through the available items
			for(int i=0; i<avalibleItems.length; i++) {
				// checks if name contains cookie
				if(avalibleItems[i].getName().toLowerCase().contains("cookie")) {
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
			}
		}
		// if cookie catastrophe does not happen prints nothing happened
		else
			System.out.println("Nothing happened");
		// returns total money lost
		return totalMoneyLost;
	}

	public static void main(String[] args) {
		Scanner userInput = new Scanner(System.in);
		int userChoice;
		int subChoice;
		// one menu and one customer are used for the whole program so nothing is lost between options
		itemMaintenance itemMaintenance = new itemMaintenance();
		Customer customer = new Customer("Customer", "");
		
		System.out.println("Welcome to the Cookie monster's cookie cart");
		do {
			userChoice = Utils.inputIntegerbetween(menuOptions(), 1, 6);
			
			if(userChoice == 1) {
				do {
					subChoice = Utils.inputIntegerbetween("Welcome to Item Maintenance \n\t 1) Add New Food Item \n\t 2) Remove Food Item from Menu  \n\t 3) Update Inventory  \n\t 4) Return to Main Menu", 1, 4);
					// options for item maintenance subMenu
					if( subChoice == 1) {
						System.out.println("Please enter the item name you want to add to the menu: ");
						String itemName = userInput.nextLine();
						System.out.println("Please enter the item description you want to add to the menu: ");
						String description = userInput.nextLine();
						System.out.println("Please enter the item id you want to add to the menu: ");
						String id = userInput.nextLine();
						int itemCost = Utils.inputIntegerLow("Please enter the cost of the item",0);
						int itemPrice = Utils.inputIntegerLow("Please enter the price of the item",0);
						int quantity = Utils.inputIntegerLow("Please enter the amount of this item you will have on this menu: ",0);
						itemMaintenance.addItem(itemName, description, quantity, itemCost, itemPrice,id);
						System.out.println(itemName+" was added");
					}
					else if(subChoice == 2) {
						System.out.println("What food item would you like to remove from menu");
						String itemName = userInput.nextLine();
						if(itemMaintenance.removeItem(itemName))
							System.out.println(itemName+" was removed");
						else
							System.out.println("this item does not exist");
					}
					else if(subChoice == 3) {
						System.out.println("Please enter the item name");
						String name = userInput.nextLine();
						int quantity = Utils.inputIntegerLow("Please enter quantity of the item", 0);
						if(itemMaintenance.updateInventory(name, quantity))
							System.out.println("Inventory updated");
						else
							System.out.println("this item does not exist");
					}
				}while(subChoice != 4);
			}
			
			else if(userChoice == 2) {
				do {
					// Menus for sell items subMenu
					subChoice = Utils.inputIntegerbetween("Welcome to the sell item menu \n\t 1) Add item to current order \n\t 2) Remove an item from current order \n\t 3) View current order \n\t 4) Clear current order \n\t 5) Cash out customer \n\t 6) Return to main menu",1,6);
					if( subChoice == 1) {
						System.out.println("Please enter the item you wish to purchase");
						String name = userInput.nextLine();
						item item = itemMaintenance.menuItem(name);
						if(item == null)
							System.out.println("this item does not exist");
						else if(itemMaintenance.sellItem(item.getName(), 1)) {
							customer.addItem(item.getName(), item.getItemPrice(), item.getItemCost());
							System.out.println(item.getName()+" was added to the order");
						}
						else
							System.out.println("this item is out of stock");
					}
					else if( subChoice == 2) {
						System.out.println("Please enter the item you wish to remove");
						String name = userInput.nextLine();
						if(customer.removeItem(name)) {
							itemMaintenance.returnItem(name, 1);
							System.out.println(name+" was removed from the order");
						}
						else
							System.out.println("this item is not in the order");
					}
					else if( subChoice == 3) {
						System.out.println(customer);
					}
					else if( subChoice == 4) {
						// puts every item back in stock before clearing the order
						for(String name : customer.getRecipt())
							itemMaintenance.returnItem(name, 1);
						customer.clearCurrentOrder();
						System.out.println("Order cleared");
					}
					else if( subChoice == 5) {
						customer.cashOut();
					}
				}while(subChoice !=6);
			}
			
			else if(userChoice == 3) {
				//menu for itemLookup subMenu
				do {
					subChoice = Utils.inputIntegerbetween("Welcome to the item lookup menu \n\t 1) Display all items in stock \n\t 2) Display a menu item by item ID or name \n\t 3) Display items that have a stock level of zero \n\t 4) Return to main menu",1,4);
					if( subChoice == 1) {
						itemMaintenance.itemsInStock();
					}
					else if( subChoice == 2) {
						System.out.println("Please enter the item name or ID");
						item item = itemMaintenance.menuItem(userInput.nextLine());
						if(item == null)
							System.out.println("this item does not exist");
						else
							System.out.println(item);
					}
					else if( subChoice == 3) {
						System.out.println("Items that have a stock level of 0:");
						itemMaintenance.zeroStockLevel();
					}
				}while(subChoice !=4);
			}
			
			else if(userChoice == 4) {
				customer.displayBusinessStatus();
			}
			
			else if(userChoice == 5) {
				System.out.println("1/4 CHANCE FOR COOKIE MONSTER TO EAT HALF THE COOKIES");
				System.out.println("Profit lost: $"+ cookieCatastrophe(itemMaintenance.getItems()));
			}
		}while(userChoice != 6);
		// if user selected to quit program
		
		System.out.println("Thank you for using the Cookie monster's cookie cart");
	}

}
