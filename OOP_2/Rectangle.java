package OOP_2;
public class Rectangle extends Shape {
    int width;
    int height;
    
    public Rectangle (int width,int height){
        this.width = width;
        this.height = height;
    }

    @Override
    double calculateArea() {
        if(width <=0 || height<=0){
            System.out.println("Invalid dimensions");
            setArea(0);        
            return 0;          
        } else {
            double result = width * height;
            setArea(result);
            return result;     
      
            
        }
    }

  
    
}
