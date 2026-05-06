import java.util.*; 

public class SelectionSort{
    void Sort(int arr[]){
        int n = arr.length;

        for(i=0; i<n-1; i++){
            int min_idx = i; 

            for(j = i + 1; j<n; j++){
                if(arr[j] < arr[i]){
                    min_idx = j; 
                }
            }

        int temp = arr[min_idx]; 
        arr[min_idx] = arr[i]; 
        arr[i] = temp;

        }
    }

    void printArray(int arr[]){
        int n = arr.length; 

        for(int i = 0; i<n; i++){
            System.out.print(arr[i] + " "); 
        }
        System.out.println();
    }

    public static void main(String args[]){
        Scanner s = new Scanner(System.in); 

        System.out.println("Enter the number of elements "); 
        int n = s.nextInt(); 
    }


}