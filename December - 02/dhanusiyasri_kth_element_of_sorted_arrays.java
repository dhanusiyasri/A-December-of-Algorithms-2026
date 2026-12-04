import java.util.Scanner;
class dhanusiyasri_kth_element_of_sorted_arrays{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        int k=sc.nextInt();
        int[] a=new int[n];
        int[] b=new int[m];
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        for(int i=0;i<m;i++){
            b[i]=sc.nextInt();
        }
        int i=0,j=0;
        int count=0;
        int ans=0;
        while(count<k){
            if (i<n && j<m) {
                if (a[i]<b[j]) {
                    ans=a[i];
                    i++;
                } else{
                    ans=b[j];
                    j++;
                }
            } else if(i < n) {
                ans=a[i];
                i++;
            } else {
                ans=b[j];
                j++;
            }
            count++;
        }
        System.out.println(ans);
        sc.close();
    }
}