import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner s =new Scanner(System.in);
        System.out.println("enter the limit of array");
        int size = s.nextInt();
        int []arr = new int[size];
        System.out.println("enter elements of the array");
        for(int i=0; i<size; i++){
            arr[i] = s.nextInt();
        }
    //   System.out.println("display array");
    //     for(int i=0; i<size; i++){
    //         System.out.println(arr[i]);
    //     }
        int j=0;
        int[]Array = new int[size];
        for(int i=0;i<size;i++){
            if(arr[i]<0){
                Array[j]=arr[i];
                j++;
            }
        }
        for(int i=0;i<size;i++){
            if(arr[i]>0){
                 Array[j]=arr[i];
                 j++;
                //System.out.println(arr[i]);
            }
        }
         System.out.println("display the required array");
        for(int i=0; i<size; i++){
            System.out.println(Array[i]);
        }
        
    }
}