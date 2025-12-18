package OOP_2;
public abstract  class Shape {
    private double area;
    
    abstract double calculateArea();
    
    void setArea(double area) {
      this.area = area;
     }
    
    double getArea(){
        
        return area;
        
    }
    
    void printShapeType(){
        System.out.println("This is a shape.");
    }
    
}
