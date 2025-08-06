public class JaggedArray2D {

    public static void main(String[]args){

        //Declaring 2D array with 2rows
        int arr[] [] = new int[2] [];

        //Making the above array jagged
        arr[0] = new int[3];

        arr[1] = new int[2];

        //initialing array
        int count =0;
        for (int i=0; i<arr.length;i++)
            for(int j=0; j<arr[i].length;j++)
                arr[i][j]=count++;

        //printing the array values
         for (int i = 0; i<arr.length; i++){


             for (int j=0; j<arr[i].length;j++) {


                 System.out.print(arr[i][j] + " ");
             }
                 System.out.println();


        }
    }
}
