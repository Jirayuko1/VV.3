package Polymorphism;
public class ProductDisplay {
    
    public void showProduct(String name ){
        System.out.println(name);
    }
    public void showProduct(String name, double price){
        System.out.println("Name : " + name + " > "+ "Price : " +price );
        
    }
    public static void main(String[] args) {
        ProductDisplay ss = new ProductDisplay ();
                ss.showProduct("SD");
                ss.showProduct("SD",520.0);
    }
}
