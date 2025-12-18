package Polymorphism;
public class TaxCalculator {
    
    public void calculateTax(double salary ){
        double salaryy = salary*0.1;
        System.out.println(salary-salaryy);
    }
    public void calculateTax(double salary, double bonus ){
           double salaryy = (salary+bonus)*0.12;
        System.out.println((salary+bonus)-salaryy);
    }
    public static void main(String[] args) {
        TaxCalculator ss = new TaxCalculator ();
                ss.calculateTax(10000.0);
                ss.calculateTax(10000.0,300.0);
    }
}
