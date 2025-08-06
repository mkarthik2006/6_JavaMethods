public class JaggedArray {

    public static void main(String[]args){

        int row =5;

        //declare 2D array with 5rows
        int arr[] []= new int[row][];

        //creating 2D array such that row increasing so on
        for(int i=0; i<arr.length;i++)
            arr[i]=new int[i+1];

        //initialise the array
        int count =0;
        for (int i=0; i<arr.length;i++)
            for (int j=0; j<arr[i].length; j++)
                arr[i][j]=count++;

        //printing the 2D jagged array
        for (int i=0; i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }

}
