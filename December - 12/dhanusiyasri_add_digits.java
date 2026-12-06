import java.util.Scanner;
class dhanusiyasri_add_digits{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        sc.close();
        int sum=0;
        while(num>0){
            sum+=num%10;
            num/=10;
            if(num==0 && sum>=10){
                num=sum;
                sum=0;
            }
        }
        System.out.println(sum);
    }
}