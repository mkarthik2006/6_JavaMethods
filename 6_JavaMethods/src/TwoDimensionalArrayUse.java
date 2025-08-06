public class TwoDimensionalArrayUse {

    public static void main(String[]args){
        //Rows and Columns in Array
        int n = 2;

        int m= 2;

        //Array declaration

        int[] [] arr = new int[n] [m];

        int it=1;

        //Assigning values to the Array
        for (int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                arr[i] [j] = it;
                it++;
            }
        }

        //Printing the Array
        for(int i=0; i<n; i++){
            for (int j=0; j<m; j++)
                System.out.print(arr[i] [j]+ " ");
            System.out.println();
        }


    }
}
