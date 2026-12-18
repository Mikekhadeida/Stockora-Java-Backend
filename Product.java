public class Product {
 //create an OOP (Object Oriented Programming -> Classes and Objects)
//  Declaring private variables.
//  Creating a class.
//  Assigning constructor parameters to variables.
//  Creating setter methods.

   //Instance variables (Attributes)
   private int id =0; 
   private String name; 
   private double price = 0.0; 
   private int quantity = 0;
   public char[] getName; 

   //constructor
   public Product(int id, String name, double price, int quantity ){
    this.id=id;
    this.name=name;
    this.price=price;
    this.quantity=quantity;
   }

   // since its private, create a getter to return the actual display result 
   // which is on Main class "getID" and etc.
   public int getID(){
    return id;
   }

   public String getName(){ 
    return name;
   }

   public double getPrice(){ // getPrice -> 	Read the current price
    return price;
   }

   public int getQuantity(){
    return quantity;
   }
   //use void because we're modifying information, not returning anything.
   public void setPrice(double price){  //setPrice -> Change the current price 
    this.price=price;
   }

   public void setQuantity(int quantity){
    this.quantity=quantity;
   }

   //Inventory validation, 
   //Imagine another customer wants to purchase 40 chairs, but you only have 25 chairs remaining.
   public void processOrder( int orderQuantity){ // no longer need "int orderQuantity = 10; from Main.java"  
      if(orderQuantity<=0){
         System.out.println("Invalid order quantity");
      } else if(orderQuantity> getQuantity()){
         System.out.println("Not Enough inventory");
      }else{
         //accepts and update the new updateQuantity
         int updateQuantity = getQuantity() - orderQuantity; 
         setQuantity(updateQuantity);
         System.out.println("Process the order !!");
         System.out.println("Remaining Inventory " + getQuantity());
      }
   }

}