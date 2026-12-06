import java.util.Scanner;
class dhanusiyasri_smallest_subarray{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int x= sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        sc.close();
        int minLength=n+1;
        int sum=0;
        for(int i=0;i<n;i++){
            sum=0;
            sum+=arr[i];
            if(sum>x){
                    minLength=1;
                    break;
            }
            for(int j=i+1;j<n;j++){
                sum+=arr[j];
                if(sum>x){
                    if(j-i+1<minLength){
                        minLength=j-i+1;
                    }
                    break;
                }
            }
        }
        if(minLength==n+1){
            System.out.println("0");
        }
        else{   
        System.out.println(minLength);
        }
    }
}