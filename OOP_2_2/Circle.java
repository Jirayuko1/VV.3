package OOP_2_2;
public class Circle extends Shape {
double radius;

    public Circle (double radius){
        this.radius = radius;
    }
    
    @Override
    void calculateArea() {
    if(radius <= 0){
        System.out.println("Invalid radius");
        setArea(0);
        
    }else{
        double Result = Math.PI * radius *radius;
        setArea(Result);
            }
    }
    
}
