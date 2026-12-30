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
	private item [] items; //Private string array items for strings
	private int [] quantities; //Private int array quantities for specified int values
	private int size; //Private int variable size sets the size of the array
	private int currentLast; //Private int variable currentLast counts the last position in the array
	
	//addItem 
	//adds a item and its quantity to the arrays items and quantities but before they are added checks if there is room

	public void addItem(String itemName, String description, int quantity,
			double itemCost, double itemPrice, String id) {
		
		int position;
		
		if(isFull()){
			resizeArray();
		}
		position = searchItem(itemName);
		
		if(position != -1)
			items[position].increaseQuantity(quantity);
		else {
			items[currentLast].setData(itemName,description, quantity, itemCost,itemPrice);
			currentLast++;
		}
	}
	
	//isFull 
	//returns a boolean, used to check the size of an array
	private boolean isFull() { //called when size of an array needs to be checked 
		return currentLast == size; //returns false if not equal values returns true if equal values
	}
	//removeItem
	//returns a void, used to remove a specific item 

	public void removeItem(String itemName) {
		boolean found = false;
		item [] tempArrayItems = new item [items.length];
		int [] tempArrayQuantities = new int [items.length];
		int position = 0;
		for(int i = 0;i<items.length; i++) {
			if(items[i].getName().contentEquals(itemName)) {
				found = true;
				position = i;

				for(int j = 0; j<items.length;j++) {
					if(j!=i) {
						tempArrayItems [j] = items[j];
						tempArrayQuantities [j] = quantities[j];
					}
				}
			}
			
		}
		items = tempArrayItems;
		quantities = tempArrayQuantities;
	}
	//resizeArray
	//resizes the arrays items and quantities by doubling the original size
	private void resizeArray() {
		size = size*2; //doubles the size
		String[]tempItems = new String[size]; //sets the temp arrays to the new doubled size 
		int []tempQuantities = new int[size];
		
		for(int i=0; i<currentLast; i++) { //goes through each position until the last position
			tempItems[i]= items[i]; //each item and quantity at the same position are added to the temp arrays at the same time
			tempQuantities[i]= quantities[i];
		}
		items = tempItems; //sets the original arrays to the temp arrays
		quantities = tempQuantities;
		
	}
	
	//sellItem
	//sells items by searching through array items until 
	//found then subtracts the amount (number) from the quantities array
	//with the corresponding position as the item array
	public boolean sellItem(String name,int number) {
		boolean found = false; //boolean found set to false until found true
		int position = 0; //int positions set at 0 until the item position found to then be set to the items position
		for(int i=0; i<currentLast; i++) {
			if(items[i].getName().contentEquals(name)) { //Searches the array and checks if the item is the same
				found = true;
				position = i; //sets the position equal to the item position
			}
			
		if(found) {
			if(quantities[position]>=number) //If the quantity is greater than the amount that wants to be 
				quantities[position]=-number; //taken away then the amount will be removed by the number specified 
			return true;
		}
		
		
		}
		return false; //If the quantity is not greater then the amount will not be subtracted as there can not be negative items
	}
	
	//toString 
	//adds arrays to a strings in a array format
	public String toString() {
		String temp = "["; //temp holds a square bracket
		for(int i=0;i<currentLast;i++){
			temp = items[i]+ " " + quantities[i] + ","; //adds the arrays and their contents
		}
		
		if (currentLast == 0) //If nothing is inside the arrays then empty brackets will be returned
			return "[]";
	
		else
			return temp.substring(0,temp.length()-1)+"]"; //returns a string with the contents of the arrays and a closing bracket
	}
	
	//searchItem
	//searches through the items array until item found
	private int searchItem(String name) {
		boolean found = false; //boolean found set false until found
		int position = 0; //int position set to 0 until set to position i
		for(int i=0;i<currentLast;i++) {
			if(items[i].getName().contentEquals(name)) {
				found = true; //loops until the name matches with a item name in array items
				position =i;
				break; //breaks loop when found
			}
		}
		
		if(found) //returns the position item found at
			return position;
		else 
			return -1; 
	} 
	//created by Michael
	//updateInventory
	//updates the quantity in the items array 
	public void updateInventory(String name,int quantity) {
		int position; //int position empty to set positioning
		position = (searchItem(name)); //Searches for the item by name then logs the position
		if (position!=-1) { //if the item exists then the user will be prompted for the new quantity of the item
			quantity = Utils.inputIntegerLow("please enter the quantity of this item",0);
			items[position].setQuantity(quantity);
		
		}
		else //else the item is not found and can not be updated
			System.out.print("this item does not exist ");
		
			
	}
	// created by Michael
	//zeroStockLevel
	//gets the name of the item that has a stock level of 0
	public String zeroStockLevel(item[] item) {
		String name; //String name is a empty string variable
		int temp; //int temp is a empty integer variable
		for(int i=0; i<currentLast;i++) {
			temp = items[i].getQuantity(); //for each item at position i of the items array
			if (temp ==0)				   //the quantity is acquired and set to temp to be 
				name = item[i];			   //put through a if statement checking if the quantity is 0
				return name;               //then captures the name and returns it
			
		}
	}
	//itemsInStock 
	//displays the item and its corresponding quantity from the items and quantity arrays
	public void itemsInStock (String [] quantity, String [] items) {
		System.out.print("Items in Stock: \n");
		for( int i = 0; i<quantity.length; i++) { //for loop loops each time adding a new line with a different item name number and quantity until the end of the array
			System.out.println("\t Item #"+(i+1)+" \t\t "+quantity[i]+" \t\t "+items[i]);	
		}
	}
	//menuItem
	//gets the data corresponding to the contents of itemName 
	public String menuItem(item item[]) {
		item item = new item();
		return item.copyData(item[]);
	}
}