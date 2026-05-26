public class Product{
private String id;
private String name;
private double price;
private int stock;
private boolean available;

public Product (){
    this.id = "123";
    this.name = "balón trionda";
    this.price = 1000000;
    this.stock = 100;
    this.available = true;

}

public Product (String id, String name, double price, int stock, boolean available){

    this.id = id;
    this.name = name;
    this.price = price;
    this.stock = stock;
    this.available = available;
   
    }

     public String getId(){
        return this.id;
     }
     public String getName(){
        return this.name;
     }
     public double getPrice(){
        return this.price;
     }
     public int getStock(){
        return this.stock;
     }
     public boolean getAvailable(){
        return this.available;
     } 

     public void setId(String id){
        this.id = id ;
     }

     public void setName(String name){
        this.name = name;
     }
     public void setPrice(double price){
        this.price = price;
        if (price < 0) {
            System.out.println("ingresa un precio justo tacaño");
        }
        else{
            this.price = price;
        }
     }
     public void setStock(int stock){
        this.stock = stock;
        if (stock < 0) {
            System.out.println("ingresa una cantidad justa tacaño");
        }
        else{
            this.stock = stock;
        }
     }
     public void setAvailable(boolean available){
        this.available = available;
     }
     public String toString() {
        return "ID: " + this.id + "\n" +
               "Nombre: " + this.name + "\n" +
               "Precio: $" + this.price + "\n" +
               "Stock: " + this.stock;
    }
}