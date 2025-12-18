package OOP_1_2;
public class Circle implements Shape {
    double radius;
    
    public Circle (double radius){
        this.radius = radius;
    }

    @Override
    public void calculateArea() {
  if(radius <= 0){
      System.out.println("Invalid radius");
  }else{
            System.out.printf("Result : %.2f", Math.PI * radius * radius);
  }
    }

    @Override
    public void setArea() {
    
    }
    
}
