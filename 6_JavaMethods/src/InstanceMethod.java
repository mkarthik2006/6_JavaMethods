class Test{

    String n = "";

    //Instance method
    public void test (String n){
        this.n = n;
    }
}
public class InstanceMethod {

    public static void main (String[]args){

        //creating instance of the class
        Test t = new Test();

        t.test("Karthik");

        System.out.println(t.n);
    }
}
