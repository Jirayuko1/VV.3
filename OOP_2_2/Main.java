package OOP_2_2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Input radius :");
        double a = input.nextDouble();
        
        Circle cc = new Circle(a);
        cc.calculateArea();
        System.out.println("Area :"+cc.getArea());
    }
}
