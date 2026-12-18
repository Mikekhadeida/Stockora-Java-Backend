public class Main{ 
    public static void main(String[] args){
        //Create 2 product pbjects with "new" 
        Product p1 = new Product(101, "Chair", 129.99, 30);
        Product p2 = new Product(102, "Desk", 249.99, 15);
        // System.out.println(p1.name);

        // using to retrive getter to display
        System.out.println("Product 1: " + p1.getID()+" "+ p1.getName() +" "+ p1.getPrice() +" "+ p1.getQuantity());
        System.out.println("Product 2: " + p2.getID() +" "+ p2.getName() +" "+ p2.getPrice() +" "+ p2.getQuantity());

        // int orderQuantity = 27;  
        // p1.processOrder(5);
        // p1.processOrder(10);
        // p2.processOrder(3); 

        // Java allows you to use your own custom classes as data types inside an ArrayList.
        // ArrayList<Product> inventory = new ArrayList<>();
        InventoryService service = new InventoryService(); 
        service.addProduct(p1);
        service.addProduct(p2);
        service.displayProducts(); //Display the product
        service.getTotalQuantity(); //Display The total of Quantity of total for Products

        System.out.println("Total quantity: " + service.getTotalQuantity());

        //  Product foundProduct = service.findProduct(102); with System.out.println("Product found: "+foundProduct.getName() ); for options
         // Product — data type.
        // foundProduct — variable holding the Desk object.
        // findProduct(102) — method that searches for the Desk.

        if(service.findProduct(102)==null){
            System.out.println("Product not found");
        }else{
            System.out.println("Product found: "+service.findProduct(102).getName() ); // method chaining
        }
    }   
}

//dashboard, analytics and reports