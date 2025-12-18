package Person_Inheritance;
public class Manager extends Employee {
    String department;
    
     public Manager(String name, double salary, String department) {
        super(name, salary);
        this.department = department;
    }
     
     public void setdepartment(String department){
          this.department = department;
     }
     
     public String department (){
         return  department;
     }
    
        @Override
    public void showInfo(){
        super.showInfo();
        System.out.println("Department : "+department);
        
    }
       public static void main(String[] args) {
        Manager Em = new Manager("SD",1000,"IT");
        Em.showInfo();
    }
    }

