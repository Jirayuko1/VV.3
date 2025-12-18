package Polymorphism;
public class AreaCalculator {


    public void calculateArea (int side){
        System.out.println(side * side);
    }
     public void calculateArea (int length, int width){
         System.out.println(length * width);
     }
     public static void main(String[] args) {

            AreaCalculator ss = new AreaCalculator ();
                ss.calculateArea(5);
                ss.calculateArea(5,3);
}
}
