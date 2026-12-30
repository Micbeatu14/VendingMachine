/*public class Item
 * 
 * Code Originally Created By Mr. Di Antonio
 * This class holds the methods that 
 * adds items, searches for items, vends items,
 * resizes and gets the price of items all in arrays.
 * 
 * Created By: Michael
 * Commented By: Dario Baric and Michael
 * Created for: Mr Di'Antonio
 * Class ICU 4U1
 * Filename: Cookie Assignment
 * 
 * Project Started on: October 25 2022
 * Project Finished on: November 4 2022
 */
public class item {

	private String name; //Private String name
	private String description; //Private String description
	private int quantity; //Private int quantity 
	private double itemPrice; //Private double itemPrice 
	private double itemCost; //Private double itemCost
	private String id = ""; //Private String id
	
	public void setData(String name, String description, int quantity,
			double itemPrice, double itemCost) { //Sets the private values equal to the parameters
		this.name = name; //Calls the private variables
		this.description = description; //^
		this.quantity = quantity;       //^
		this.itemPrice = itemPrice;     //^
		this.itemCost = itemCost;       //^
	}
	
	public void copyData(item source) {
		setData(source.getName(),source.getDescription(),source.getQuantity(),
				source.getItemPrice(),source.getItemCost());
		setId(source.getId());
	}
	
	//Returns description
	public String getDescription() {
		return description;
	}
	
	public int getQuantity() { //Getter for the quantity of the item
		return quantity;
	}
	
	public double getItemCost() { //getter for the item cost
		return itemCost;
	}
	
	public double getItemPrice() { //getter for the price the item is being sold at
		return itemPrice;
	}
	
	public String getName() { //getter for item name
		return name;
	}
	
	public String getId() { //getter for item id
		return id;
	}
	
	public void setId(String id) { //setter for item id
		this.id = id;
	}
	
	//Returns name quantity price and cost of a item formatted nicely
	public String toString() { 
		return name +
				" (ID: "+ id + ", " + description + ")" +
				" Quantity: "+ quantity +
				" Price: $"+ itemPrice + 
				" Cost: $"+itemCost;
	}
	
	//Decreases a specified quantity with a specified value
	public void decreaseQuantity(int value) {
		if (quantity - value <0)
			return;
		quantity -= value;
	}
	
	//Increases a specified quantity with a specified value
	public void increaseQuantity(int value) {
		quantity += value;
	}
	// allows user to set quantity of item
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
}
