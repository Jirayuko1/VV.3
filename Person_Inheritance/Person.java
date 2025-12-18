package Person_Inheritance;

public class Person {
    private String name;
    private int age;
    
    public Person(String name,int age){
        this.name=name;
        this.age=age;
        
    }
    public String getname(){
        return name;
    }
        public int getage(){
        return age;
}
    public void setage(int age){
        if(age > 0){
        this.age=age;
    }else{System.out.println("Invalid Age");}
    }
        public void setname (String name){
            this.name=name;
        }
        public void showInfo(){
            System.out.println("Name: " + name);
            System.out.println("Age: " + age);
        }
    
}
