public class App {
    public static void main(String[] args) throws Exception {
        
        Product product1 = new Product("1","Balon trionda", 1000000, 100, true );
        Product product2 = new Product();

        product1.setName("album del mundial");
        product1.setPrice(40000);
        product1.setStock(20);
        

        // --- PRODUCTO 1 ---
        System.out.println("producto 1");
        System.out.println("ID: " + product1.getId());
        System.out.println("Nombre: " + product1.getName());
        System.out.println("Precio: $" + product1.getPrice());
        System.out.println("Stock: " + product1.getStock());
        System.out.println("Available: " + product2.getAvailable());
        
        System.out.println();

        // --- PRODUCTO 2 ---
        System.out.println("producto 2");
        System.out.println("ID: " + product2.getId());
        System.out.println("Nombre: " + product2.getName());
        System.out.println("Precio: $" + product2.getPrice());
        System.out.println("Stock: " + product2.getStock());
        System.out.println("Available " + product2.getAvailable());

        
    

    }
}
