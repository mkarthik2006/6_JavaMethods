class Student{

    public int roll_no;
    public String name;

    Student(int roll_no, String name){
        this.roll_no = roll_no;
        this.name = name;

    }
}
public class ArrayOfObjects {

    public static void main(String[]args){

        Student[] arr;

        arr= new Student[5];

        arr[0] = new Student(1, "Karthik");

        arr[1] = new Student(2, "Vijay");

        arr[2] = new Student(3, "Harini");

        arr[3] = new Student(4, "Sahana");

        arr[4] = new Student(5, "Pugal");

        for(int i=0; i<arr.length; i++){
            System.out.println("Element at:"+i+" Roll: "+arr[i].roll_no+" Name: "+arr[i].name);
        }



    }
}
