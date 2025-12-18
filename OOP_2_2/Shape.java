package OOP_2_2;
public abstract class Shape {
    private double area;
    
    abstract void calculateArea();
    
    void setArea(double area){
        this.area = area;
    }
    
    double getArea(){
        
        return area;
    }
    
  void printShapeType(){
      System.out.println("This is a shape.");
  }  
}
