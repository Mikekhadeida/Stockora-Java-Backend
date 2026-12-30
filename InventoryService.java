import java.util.ArrayList; 
public class InventoryService {   
        // ArrayList<Product> inventory = new ArrayList<>();
        private final ArrayList<Product> inventory = new ArrayList<>();

        //adds a new product - 	O(1)
      public void addProduct(Product product) {
        inventory.add(product);
    }

    //create to display all the products - O(n)
    public void displayProducts(){ // no paramater needed 
        for(Product product : inventory){
            System.out.println(product.getName() +" - $" + product.getPrice());
        }
    }

    //Create a method for for number return for Main.java for wesbites - O(n)
    public int getTotalQuantity(){ // 	
        int totalQuantity=0; // make sure add inside the method to reset every time!!
        for(Product product : inventory){
            totalQuantity = totalQuantity + product.getQuantity();
        }
        return totalQuantity;
    }

    // Searches for a product by ID and returns null if not found.
    // Time complexity: O(n) due to linear search.
    // Space complexity: O(1).
    public Product findProduct(int id) {
        for (Product product : inventory) {
            if (id == product.getID()) {
                return product;
            }
        }
        return null;
    }

    // Removes an existing product from the inventory.
    // Time complexity: O(n) due to linear search and element shifting.
    // Space complexity: O(1).
    public boolean removeProduct(int ID) {
        Product product = findProduct(ID);

        if (product == null) {
            return false;
        }

        inventory.remove(product);
        return true;
    }
    
    // Updates the stock quantity of an existing product.
    // Time complexity: O(n) due to linear search.
    // Space complexity: O(1).
    public boolean updateProductQuantity(int ID, int quantity) {
        Product product = findProduct(ID); //O(n) uses enhance loop to find the product

        // Reject missing products and negative quantities.
        if (product == null || quantity < 0) {
            return false;
        }
        // Updates the existing product with the new stock quantity.
        product.setQuantity(quantity); 
        return true;
    }
}
