package Polymorphism;
public class Converter {

    public void convert (int value ){
          double SD = (double) value; 
          System.out.println(SD);
    }
        public void convert (double value ){
          int SD = (int) value; 
          System.out.println(SD);
    }

        public void convert(String value) {
        int SD = Integer.parseInt(value);
        System.out.println(SD + 10);
    }
      public static void main(String[] args) {
        Converter ss = new Converter ();
                ss.convert(5);
                ss.convert(7.12);
                ss.convert("5");
    }
}