/*public class vendingMachine
 * 
 * Code Originally Created By Mr. Di Antonio
 * This class adds items, searches for items, vends items,
 * resizes and gets the price of items all in arrays.
 * 
 * Created By: Michael Salama
 * Commented By: Dario Baric
 * Created for: Mr Di'Antonio
 * Class ICU 4U1
 * Filename: Cookie Assignment
 * 
 * Project Started on: October 25 2022
 * Project Finished on: November 4 2022
 */

public class vendingMachine {

	private item [] items; //Private array items 
	private int size; //Private integer size
	private int currentLast; //Private integer currentLast
	
	public vendingMachine(int size) {
		if (size<0) //Size can not be less than 0
			throw new IllegalArgumentException("Cannot create a vending " 
					+ "Machine with negative items for sale"); //Error Message
		
		items = new item[size]; 
		
		for(int i = 0; i<size; i++)
			items [i] = new item(); //Stores new item in the array of items
		
		this.size = size; //Calls the private int size and 
		                 //sets the size of equal to the entered size
		
	}
	
	public void addItem(String itemName, String description,
			int quantity, double itemCost, double itemPrice) {
		int foundPosition;
		
		if(isFull()) //Checks if the space for new items is full
			resizeArray(); //Doubles the array allowing user to add more items
		
		foundPosition = searchItem(itemName);
		
		if(foundPosition !=-1)
			items[foundPosition].increaseQuantity(quantity); //Increases the quantity
		else {
			items[currentLast].setData(itemName,description,quantity,itemPrice,itemCost);
			currentLast++;
		}
	}
		public void resizeArray() {
			size = Math.max(1, size*2); //Doubles the size of the array
			item [] tempItems = new item[size];
			
			for(int i=0; i<size; i++)
				tempItems[i]= new item(); //Adds new item
			for (int i =0; i<items.length; i++)
				tempItems[i].copyData(items[i]); //Sets the item 
			
			items = tempItems;
			
		}
		
	private boolean isFull() {
		
	return currentLast == size;	//Sets the currentLast to the int variable size was last on
		
	}
	
	private int searchItem(String name) {
		boolean found = false;
		int position = 0;
		
		for(int i=0; i<currentLast; i++) 
			if(items[i].getName().contentEquals(name)) {
				found = true; //^Searches the array for the name and 
				position = i;  //checks if they are the same using contentEquals
				break; //Breaks the loop search
			}
		if(found)
			return position; //Returns the position
		else 
			return -1;
	}
	
	 public boolean vendItem(String name) {
		 int foundPosition = searchItem(name);
		 
		 if(foundPosition != -1) {
			 items[foundPosition].decreaseQuantity(1); //Decreases the quantity of 
			 										  //the item by 1
			 return true;
			 
		 }
		 else  //If not found items is not removed
			 return false;
	 }
	 
	 public double getPrice (String name) {
		 int foundPosition;
		 foundPosition = searchItem(name); //Searches the array based on the items name
		 
		 if(foundPosition != -1)
			 return items[foundPosition].getItemPrice(); //If item found the price is then outputed
		 
		 return 0; //If item not found a value of 0 is returned
	 }
	 
	 public String toString() {
		 
		 String temp = "[";
		 
		 for (int i = 0; i< currentLast; i++)
			 temp += items[i].toString()+","; //Adds items to the string temp
		 
		 if (currentLast == 0)
			 return "[]"; //Returns a empty array/string when currentLast is equal to 0
		 else
			 return temp.substring(0,temp.length()-1)+"]"; //Outputs a string temp  
		 												  //in a array format 
	 
	 }
 }

