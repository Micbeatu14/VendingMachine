
public class cookieCatastraphe {

	private int finalLoss;
	private int cookieLost;
	private String containsCookie;
	private String name;
	private item [] items;
	private int size;
	private int currentLast;
	private int originalAmount;
	private int moneyLost;
	
	public void cookieCatastrophe() {
		if searchItem(items[]) {
			
		}
		
	}
	public void listOfItems() {
	items = new item[size];
	
	for(int i = 0; i<size; i++)
		items [i] = new item();
	
	this.size = size;
	}
	

	public void getName() {
		this.name = name;
		}
	
	public void containsCookies() {
		this.containsCookie = containsCookie;
		String containsCookie = new String ("Cookie");
	}
	
	
	
	private int searchItem(String name) {
		boolean found = false;
		int position = 0;
		
		for(int i=0; i< currentLast; i++)
			if(items[i].getName().contentEquals(containsCookie.toLowerCase())) {
				found = true;
				position = i;
				break;
			}
		if(found)
			return position;
		else 
			return -1;
	}
	

	
	
	
	/*
	 * idea -
	 * 
	 * for (int i = 0; i<vendingMachine;i++){
	 *  	vendingMachine[i] = temp
	 *  	for (int j=0;j<temp;j++)
	 *  		if(temp.contains("cookie")
	 *  			return temp;
	 *  }
	 *  
	 *   thing = temp.getQuantity/2
	 *  loss = temp - thing*price
	 *   
	 *  addToBill (cookie Monster,thing,loss)
	 *  
	 *  
	 *  
	 */
	
	
	
}
