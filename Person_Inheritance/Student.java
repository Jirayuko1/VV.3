package Person_Inheritance;

public class Student extends Person {
   private String studentID;
    
   public  Student (String name,int age,String studentID){
   super(name, age);
    this.studentID=studentID;
   }
   
   public void setstudentID(String studentID){
   this.studentID=studentID;
}
    @Override
 public void showInfo(){
 super.setname("SD");
 super.setage(20);
 super.showInfo();
 setstudentID("6752101159");
 System.out.println("studentID: " + studentID);
    
       
 }
    public static void main(String[] args) {
Student stu = new Student ("atip",18,"1159");
//        Student stu = new Student ();
                stu.showInfo();
    }
}
