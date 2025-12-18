package Polymorphism;

public class Cal {

    public void calculator (int a ,int b){
int aa =a/b;
System.out.println(aa);
}
        
     public void calculator (double a ,double b){
double aa = a/b;
    System.out.printf("%.3f" ,aa);
}
         
    public static void main(String[] args) {

            Cal ss = new Cal ();
                ss.calculator(5,3);
                ss.calculator(5.0,3);

            }
}
    