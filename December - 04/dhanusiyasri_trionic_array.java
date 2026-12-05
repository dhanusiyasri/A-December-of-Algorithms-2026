import java.util.Scanner;
public class dhanusiyasri_trionic_array{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        int count = 1;
        for(int i=1; i<n; i++){
            if((count == 2 || count == 3) && arr[i] > arr[i-1]){
                count=3;
                continue;
            }
            if(count==1 && arr[i] > arr[i-1]){
                count=1;
            }
            else if((count==1 || count==2) && arr[i] < arr[i-1]){
                count=2;
            }
            else{
                count=0;
                break;
            }
        }
        System.out.println(count==3 ? "true" : "false");
        sc.close();
    }
}