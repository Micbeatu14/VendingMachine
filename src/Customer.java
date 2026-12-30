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
 * currentCount - integer variable
 * amountOwing - double variable
 * 
 */
	private String name;
	private String password;
	private String [] itemsPurchased;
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
	
	public Customer() {
		this.name = name;
		this.password = password;
		itemsPurchased = new String[10];
	}
	/*	setAmountOwing
	 * 
	 * setter for the amount the customers owes
	 */
	private void setAmountOwing(double value) {
		amountOwing = value;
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
	 * 			
	 * returns 
	 * 			: enteredPassword - string variable for the user entered password
	 * 
	 */
	public boolean loginCredentialCheck(String enteredPassword) {
		return enteredPassword.contentEquals(password);
	}
	/* addItem
	 * 
	 *  Arguments: item = items name that the user wants to purchase
	 *   		 : price = price of item
	 *   
	 *   Variables: itemsPurchased = array used to store all the items the customer wants to purchase
	 *   		  : currentCount = integer variable used to go through the array
	 *   
	 *   methods: increaseAmountOwing
	 */
	
	public void addItem(String item, double price) {
		itemsPurchased[currentCount]= item;
		increaseAmountOwing(price);
		currentCount++;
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
			purchaseHistory += itemsPurchased[i]+",";
			
		if(purchaseHistory.contentEquals(""))
			purchaseHistory = "none";
				
				return name + amountOwing + purchaseHistory;
			
		}
	/*
	 *  removeItem
	 *  
	 *  variables: 
	 *  	currebtCount - int variable
	 *  	itemsPurchased[] - string array
	 *  
	 *  this method will remove items from the users order
	 */
	public void removeItem(String item, double price) {
		itemsPurchased[currentCount]= item;
		decreaseAmountOwing(price);
		currentCount--;
	}
	/*
	 *  removeItem
	 *  
	 *  variables: 
	 *  	amountOwing - double variable
	 *  	value double variable
	 *  
	 *  this method will decrease amountOwing for items removed
	 */
	private void decreaseAmountOwing(double value) {
		amountOwing -= value;
	}
	/*
	 *  setItemsPurchased 
	 *  
	 *  setter for itemsPurchased
	 */
	public void setItemsPurchased() {
		this.itemsPurchased = itemsPurchased;
	}
	/*
	 *  clearCurrentOrder
	 *  
	 *  sets users order/ itemsPurchased array to null
	 */
	public void clearCurrentOrder() {
		for (int i=0; i<itemsPurchased.length; i++)
			itemsPurchased[i]= "null";
			
			}
	public void cashOut() {
		System.out.print("purchase history" + itemsPurchased + "Total $ = "+amountOwing);
		
	}
	
	/*
	 *  displayBusinessStatus
	 *  
	 *  Variables:
	 *  	temp - double variable
	 *  	itemsPurchased - string array
	 *  	finalAmount - double variable
	 *  
	 *  this method will display the total profit of the cookie cart after buying and selling items
	 */
	public void displayBusinessStatus() {
		double temp;
		item item = new item();
		for (int i=0; i<itemsPurchased.length;i++) {
			temp = (item.getItemCost());
	
		finalAmount += amountOwing;
		finalAmount -= temp;
		}
		System.out.print(finalAmount);
	}
	public String[] getRecipt() {
		return itemsPurchased;
	}
	}

