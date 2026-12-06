import java.util.Scanner;
class dhanusiyasri_valid_palindrome{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        sc.close();
        //implementation
        str = str.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        String rev=new StringBuilder(str).reverse().toString();
        if(str.equals(rev)){
            System.out.println("true");
        }
        else{
            System.out.println("false");
        }
    }
}