public class StaticMethod {

    public static void greet(){

        System.out.println("Hello Karthik!");
    }
    public static void main(String[]args){

        //calling method directly
        greet();

        //Using the class name method calling
        StaticMethod.greet();
    }
}
