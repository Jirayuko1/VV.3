package Person_Inheritance;
public class Employee {
    String name;
    double salary ;
    
    public Employee(String name,double salary) {
             this.name=name;
            this.salary=salary;
    }
    
    public void setname(String name){
        this.name=name;
    }
    public String name (){
        return name;
    }
        public void salary(double salary){
            if(salary>0){
        this.salary=salary;
    }
        }
    public double salary (){
        return salary;
    }
    
    public void showInfo(){
        System.out.println("Name: " + name);
            System.out.println("salary: " + salary);
    }
}
