package OOP_2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Input W :");
        int a = input.nextInt();
        
        System.out.print("Input H :");
        int b = input.nextInt();
        
        Rectangle rg = new Rectangle(a, b);
        double area = rg.calculateArea();
        System.out.println("Area = " + rg.getArea());
     
    }
}
