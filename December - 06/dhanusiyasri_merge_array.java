import java.util.Scanner;
public class dhanusiyasri_merge_array{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        int a[]=new int[n];
        int b[]=new int[m];
            for(int i=0;i<n;i++){
                a[i]=sc.nextInt();
            }
            for(int j=0;j<m;j++){
                b[j]=sc.nextInt();
            }
        sc.close();
        int arr[]= new int[n+m];
        int i=0;
        int j=0;
        int k=0;
        while(i<n || j<m){
            if(i<n && j<m){
                if (a[i]<0){
                i++;
                continue;
            } 
            if (b[j]<0){
                j++;
                continue;
                
            }
                if(a[i]<b[j]){
                    arr[k]=a[i];
                    i++;
                }
                else{
                    arr[k]=b[j];
                    j++;
                }
            }
            else if(i<n){
                if (a[i]<0){
                i++;
                continue;
            } 
                arr[k]=a[i];
                i++;
            }
            else{
                if (b[j]<0){
                j++;
                continue;   
            }
                arr[k]=b[j];
                j++;
            }
            k++;
        }
        for(int l=0;l<k;l++){
            System.out.print(arr[l]+" ");
        }
        if(k==0){
            System.out.println("[ ]");
        }
    }
}