import java.util.Scanner;
public class dhanusiyasri_friends_finishing_order{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        int[] order=new int[n];
        for(int i=0;i<n;i++){
            order[i]=sc.nextInt();
        }
        int id[]=new int[m];
        for(int i=0;i<m;i++){
            id[i]=sc.nextInt();
        }
        sc.close();
        int[] result=new int[m];
        int k=0;
        for(int i=0;(i<n&&k<m);i++){
            for(int j=0;j<m;j++){
                if(order[i]==id[j]){
                    result[k]=order[i];
                    k++;
                    break;
                }
            }
        }
        for(int i=0;i<m;i++){
            System.out.print(result[i]+" ");
        }
    }
}