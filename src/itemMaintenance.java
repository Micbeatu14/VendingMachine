/*public class itemMaintenace
 * 
 * This class holds the methods necessary to
 * integers, floats and doubles to then be called
 * within a class to input and check the value 
 * of the variable to then pass through the rest of code
 * 
 * Created By: Matthew Tian
 * Commented By: Dario Baric
 * Created for: Mr Di'Antonio
 * Class ICU 4U1
 * Filename: Cookie Assignment
 * 
 * Project Started on: October 25 2022
 * Project Finished on: November 4 2022
 */
public class itemMaintenance {
	private item [] items; //Private item array for the items on the menu
	private int size; //Private int variable size sets the size of the array
	private int currentLast; //Private int variable currentLast counts the last position in the array
	
	//creates an empty menu with room for 10 items, the array grows when it is full
	public itemMaintenance() {
		size = 10;
		items = new item[size];
	}
	
	//addItem 
	//adds a item to the array items but before it is added checks if there is room
	//if the item is already on the menu its quantity is increased instead
	public void addItem(String itemName, String description, int quantity,
			double itemCost, double itemPrice, String id) {
		int position = searchItem(itemName);
		
		if(position != -1) {
			items[position].increaseQuantity(quantity);
			return;
		}
		if(isFull())
			resizeArray();
		
		items[currentLast] = new item();
		items[currentLast].setData(itemName, description, quantity, itemPrice, itemCost);
		items[currentLast].setId(id);
		currentLast++;
	}
	
	//isFull 
	//returns a boolean, used to check the size of an array
	private boolean isFull() { //called when size of an array needs to be checked 
		return currentLast == size; //returns false if not equal values returns true if equal values
	}
	
	//removeItem
	//removes a specific item, returns false if it is not on the menu
	public boolean removeItem(String itemName) {
		int position = searchItem(itemName);
		if(position == -1)
			return false;
		
		for(int i = position; i<currentLast-1; i++) //moves every later item back one position
			items[i] = items[i+1];
		
		currentLast--;
		items[currentLast] = null;
		return true;
	}
	
	//resizeArray
	//resizes the array items by doubling the original size
	private void resizeArray() {
		size = size*2; //doubles the size
		item [] tempItems = new item[size]; //sets the temp array to the new doubled size 
		
		for(int i=0; i<currentLast; i++) //goes through each position until the last position
			tempItems[i]= items[i];
		
		items = tempItems; //sets the original array to the temp array
	}
	
	//sellItem
	//sells items by searching through array items until 
	//found then subtracts the amount (number) from its quantity
	//returns false if there is not enough of the item
	public boolean sellItem(String name,int number) {
		int position = searchItem(name);
		if(position == -1 || items[position].getQuantity() < number)
			return false; //the amount will not be subtracted as there can not be negative items
		
		items[position].decreaseQuantity(number);
		return true;
	}
	
	//returnItem
	//puts items from a cancelled order back in stock
	public void returnItem(String name,int number) {
		int position = searchItem(name);
		if(position != -1)
			items[position].increaseQuantity(number);
	}
	
	//toString 
	//adds the array to a string in a array format
	public String toString() {
		String temp = "["; //temp holds a square bracket
		for(int i=0;i<currentLast;i++){
			temp += items[i]+ ","; //adds the array and its contents
		}
		
		if (currentLast == 0) //If nothing is inside the array then empty brackets will be returned
			return "[]";
	
		else
			return temp.substring(0,temp.length()-1)+"]"; //returns a string with the contents of the array and a closing bracket
	}
	
	//searchItem
	//searches through the items array until the name or ID is found
	private int searchItem(String nameOrId) {
		for(int i=0;i<currentLast;i++) {
			if(items[i].getName().equalsIgnoreCase(nameOrId))
				return i; //returns the position item found at
		}
		for(int i=0;i<currentLast;i++) {
			if(!nameOrId.isEmpty() && items[i].getId().equalsIgnoreCase(nameOrId))
				return i;
		}
		return -1; 
	} 
	
	//created by Michael
	//updateInventory
	//updates the quantity in the items array, returns false if the item is not found
	public boolean updateInventory(String name,int quantity) {
		int position = searchItem(name); //Searches for the item by name then logs the position
		if (position == -1)
			return false;
		
		items[position].setQuantity(quantity);
		return true;
	}
	
	// created by Michael
	//zeroStockLevel
	//displays the names of the items that have a stock level of 0
	public void zeroStockLevel() {
		boolean found = false;
		for(int i=0; i<currentLast;i++) {
			if (items[i].getQuantity() == 0) {
				System.out.println("\t "+items[i].getName());
				found = true;
			}
		}
		if(!found)
			System.out.println("\t No items are out of stock");
	}
	
	//itemsInStock 
	//displays each item that is in stock and its quantity
	public void itemsInStock() {
		boolean found = false;
		System.out.println("Items in Stock:");
		for( int i = 0; i<currentLast; i++) { //for loop loops each time adding a new line with a different item
			if(items[i].getQuantity() > 0) {
				System.out.println("\t "+items[i]);
				found = true;
			}
		}
		if(!found)
			System.out.println("\t Nothing is in stock");
	}
	
	//menuItem
	//gets the item with the matching name or ID, returns null if there is none 
	public item menuItem(String nameOrId) {
		int position = searchItem(nameOrId);
		if(position == -1)
			return null;
		return items[position];
	}
	
	//getItems
	//returns only the filled part of the items array
	public item [] getItems() {
		item [] menu = new item[currentLast];
		for(int i=0; i<currentLast; i++)
			menu[i] = items[i];
		return menu;
	}
}
