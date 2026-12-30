/*
 * THIS CODE WAS ORIGINALLY CREATED BY MR.DI'ANTONIO
	 * Customer Class
	 * This class will add the item and its price to designated customer if user entered password is correct
	 * Created By: Michael Salama
	 * Commented By: Michael Salama
	 * Created for: Mr Di'Antonio
	 * Class ICU 4u1
	 * Filename: Cookie Assignment
	 * 
	 * Project Started on : October 25 2022
	 * Project Finished on :November 4 2022
	 * This Program will ask the user to input their and will allow them to purchase items and adds it to their receipt
	 * 
	 */
	

public class Customer {
/*
 * creating private variables so that it is inaccessible for other programmers 
 * 
 * variables:
 * name - string variable
 * password - string variable
 * itemsPurchased - array 
 * pricesPaid - array, price of each item in the order
 * itemCosts - array, what each item in the order cost the cart
 * currentCount - integer variable
 * amountOwing - double variable
 * finalAmount - double variable, profit from every order that was cashed out
 * 
 */
	private String name;
	private String password;
	private String [] itemsPurchased;
	private double [] pricesPaid;
	private double [] itemCosts;
	private int currentCount;
	private double amountOwing;
	private double finalAmount;
	
/*
 * parent class : Customer
 * 
 * Arguments: name = customers name
 * 			: password = customers password
 * 
 * makes a new array for each customer for their items purchased	
 */
	public Customer(String name, String password) {
		this.name = name;
		this.password = password;
		clearCurrentOrder();
	}
	/*  increaseAmountOwing
	 * 
	 * setter to increase the amount the customer owes for each purchase
	 */
	private void increaseAmountOwing(double value) {
		amountOwing += value;
	}
	/*  loginCredentialCheck
	 * 
	 * this method will check if the users password is equal to their set password
	 * 
	 *Arguments : enteredPassword = customers password
	 */
	public boolean loginCredentialCheck(String enteredPassword) {
		return enteredPassword.contentEquals(password);
	}
	/* addItem
	 * 
	 *  Arguments: item = items name that the user wants to purchase
	 *   		 : price = price of item
	 *   		 : cost = what the item cost the cart
	 *   
	 *   methods: increaseAmountOwing
	 */
	public void addItem(String item, double price, double cost) {
		if(currentCount == itemsPurchased.length)
			resizeOrder();
		itemsPurchased[currentCount]= item;
		pricesPaid[currentCount]= price;
		itemCosts[currentCount]= cost;
		increaseAmountOwing(price);
		currentCount++;
	}
	/*
	 *  resizeOrder
	 *  
	 *  doubles the size of the order arrays when they are full
	 */
	private void resizeOrder() {
		String [] tempItems = new String[currentCount*2];
		double [] tempPrices = new double[currentCount*2];
		double [] tempCosts = new double[currentCount*2];
		for (int i=0; i<currentCount; i++) {
			tempItems[i]= itemsPurchased[i];
			tempPrices[i]= pricesPaid[i];
			tempCosts[i]= itemCosts[i];
		}
		itemsPurchased = tempItems;
		pricesPaid = tempPrices;
		itemCosts = tempCosts;
	}
	/*
	 *  toString
	 *  
	 *  variables: 
	 *  	purchaseHistory - string variable
	 *  	itemsPurchased[] - string array
	 *  
	 *  this method will go through the array and return the name itemsPurchased and amountOwing
	 *  
	 *  returns name, amountOwing and purchase History
	 */
	public String toString() {
		String purchaseHistory ="";
		
		for (int i=0; i<currentCount; i++)
			purchaseHistory += "\n\t "+itemsPurchased[i]+" $"+pricesPaid[i];
			
		if(purchaseHistory.contentEquals(""))
			purchaseHistory = "\n\t none";
				
		return name + "'s order:" + purchaseHistory + "\nTotal $"+Utils.roundDouble(amountOwing, 2);
	}
	/*
	 *  removeItem
	 *  
	 *  this method will remove one item from the users order
	 *  returns false if the item is not in the order
	 */
	public boolean removeItem(String item) {
		for (int i=0; i<currentCount; i++) {
			if(itemsPurchased[i].equalsIgnoreCase(item)) {
				decreaseAmountOwing(pricesPaid[i]);
				for (int j=i; j<currentCount-1; j++) { //moves every later item back one position
					itemsPurchased[j]= itemsPurchased[j+1];
					pricesPaid[j]= pricesPaid[j+1];
					itemCosts[j]= itemCosts[j+1];
				}
				currentCount--;
				return true;
			}
		}
		return false;
	}
	/*
	 *  decreaseAmountOwing
	 *  
	 *  this method will decrease amountOwing for items removed
	 */
	private void decreaseAmountOwing(double value) {
		amountOwing -= value;
	}
	/*
	 *  clearCurrentOrder
	 *  
	 *  empties the users order
	 */
	public void clearCurrentOrder() {
		itemsPurchased = new String[10];
		pricesPaid = new double[10];
		itemCosts = new double[10];
		currentCount = 0;
		amountOwing = 0;
	}
	/*
	 *  cashOut
	 *  
	 *  prints the receipt, adds the profit from the order and starts a new order
	 */
	public void cashOut() {
		System.out.println(this);
		finalAmount += amountOwing;
		for (int i=0; i<currentCount; i++)
			finalAmount -= itemCosts[i];
		clearCurrentOrder();
	}
	/*
	 *  displayBusinessStatus
	 *  
	 *  this method will display the total profit of the cookie cart after buying and selling items
	 */
	public void displayBusinessStatus() {
		System.out.println("Total profit from sales: $"+Utils.roundDouble(finalAmount, 2));
	}
	/*
	 *  getRecipt
	 *  
	 *  returns the name of every item in the order
	 */
	public String[] getRecipt() {
		String [] receipt = new String[currentCount];
		for (int i=0; i<currentCount; i++)
			receipt[i]= itemsPurchased[i];
		return receipt;
	}
}
