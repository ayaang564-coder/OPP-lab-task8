public class Exee {
     
    public static void main(String[] args) {

        Calculator2 obj1 = new Calculator2();
        Calculator2.Calculator obj2 = obj1.new Calculator();

        obj2.sub();
        obj2.sub(10, 5);
        obj2.sub(8.5f, 3);
        obj2.sub(20, 5, 3);
    }
}
        
        
    

