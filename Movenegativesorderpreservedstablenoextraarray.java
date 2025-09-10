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
        for(int i=0; i<size; i++){
            //System.out.println(arr[i]);
            int z=i;
            if(arr[z] < 0){
                int j=z-1;
            while(j>=0) 
            {
                int c = arr[z];
                arr[z]=arr[j];
                arr[j]=c;
                j--;
                z--;
            }
            }
        }
        System.out.println("display the elements");
        for(int k=0;k< size;k++){
            System.out.println(arr[k]);
        }
        
    }
}