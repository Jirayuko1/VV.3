package Polymorphism;
public class StudentPrinter {
    public void printInfo(String name){
        System.out.println("------------------------------");
        System.out.println("Name : "+ name);
    }
    public void printInfo(String name, int age){
        System.out.println("------------------------------");
        System.out.println("Name : "+ name);
        System.out.println("age : "+ age);
    }
    public void printInfo(String name, int age, double GPA){
        System.out.println("------------------------------");
        System.out.println("Name : "+ name);
        System.out.println("age : "+ age);
        System.out.println("GPA : "+ GPA);
    }
    public static void main(String[] args) {
         StudentPrinter ss = new StudentPrinter ();
                ss.printInfo("SD");
                ss.printInfo("SS",10);
                ss.printInfo("SSDD",15,4.00);
                
    }
}
