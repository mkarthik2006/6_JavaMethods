import java.util.Scanner;

public class TwoDimensionalArrayUserIp {

    public static void main(String[]args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the no.of Row's:");

        int row = sc.nextInt();

        System.out.println("Enter the no.of Column's:");

        int col = sc.nextInt();

        int[] [] arr=new int[row] [col];

        System.out.println("Enter elements of Array:");

        for (int i=0; i<row; i++){
            for(int j=0; j<col; j++){
                arr[i] [j]=sc.nextInt();
            }
        }
        System.out.println("Elements of Array are:");

        for(int i=0; i<row; i++){
            for (int j=0; j<col; j++)

                System.out.print(arr[i] [j]+" ");

            System.out.println();

        }


        sc.close();
    }
}
