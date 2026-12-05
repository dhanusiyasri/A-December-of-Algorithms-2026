import java.util.Scanner;
public class dhanusiyasri_two_sum{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int target=sc.nextInt();
        int d=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        sc.close();
         for(int j=d;j<n;j++){
            for(int i=0;j-i>=d;i++){
                if(arr[i]+arr[j]==target){
                    System.out.println(i+" "+j);
                    return;
                }
            }
        }
        System.out.println("-1 -1");
    }
}