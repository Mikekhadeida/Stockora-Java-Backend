import java.util.ArrayList; 
public class InventoryService {   
        ArrayList<Product> inventory = new ArrayList<>();

        //adds a new product 
      public void addProduct(Product product) {
        inventory.add(product);
    }

    //create to display all the products 
    public void displayProducts(){ // no paramater needed 
        for(Product product : inventory){
            System.out.println(product.getName() +" - $" + product.getPrice());
        }
    }

    // int totalQuantity=0;
    // public void getTotalQuantity(){
    //     for(Product product : inventory){
    //         totalQuantity = totalQuantity + product.getQuantity();
    //     }
    //     System.out.println("Total quantity: "+ totalQuantity);
    // }

    //Create a method for for number return for Main.java for wesbites 
    public int getTotalQuantity(){
        int totalQuantity=0; // make sure add inside the method to reset every time!!
        for(Product product : inventory){
            totalQuantity = totalQuantity + product.getQuantity();
        }
        return totalQuantity;
    }

    //A method to Search for a product
    public Product findProduct(int id){
        for(Product product : inventory ){ //use enhance loop to search every product if ID match
            if(id==product.getID()){
                // System.out.println("Found Product Number: #" +product.getID());
                return product;  // Return the entire object 
            }
        }   
        return null;
        //T his is called a linear search,
        // Time complexity: O(n) — potentially searches every product.
        // Space complexity: O(1) — no additional collection is created.
    }
}
