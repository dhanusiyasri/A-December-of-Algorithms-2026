import java.util.Scanner;
import java.util.HashMap;
import java.util.Collections;
import java.util.Arrays;
public class dhanusiyasri_cipher_crate{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String[] arr = new String[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.next();
        }
        sc.close();
        HashMap<String, Integer> map = new HashMap<>();
        for(String str: arr){
            char[] ch = str.toCharArray();
            Arrays.sort(ch);
            String s = new String(ch);
            map.put(s, map.getOrDefault(s, 0) + 1);
        }
        System.out.println(map.size()+" "+Collections.max(map.values()));
    }
}