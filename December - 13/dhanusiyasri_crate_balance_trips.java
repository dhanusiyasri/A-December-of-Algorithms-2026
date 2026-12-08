import java.util.Scanner;
import java.util.Arrays;
public class dhanusiyasri_crate_balance_trips {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        sc.close();
        Arrays.sort(arr);
        int count = 0;
        for (int left = 0; left < n - 2; left++) {
            if (left > 0 && arr[left] == arr[left - 1]) {
                continue;
            }
            int mid = left + 1;
            int right = n - 1;
            while (mid < right) {
                int sum = arr[left] + arr[mid] + arr[right];
                if (sum == 0) {
                    count++;
                    mid++;
                    right--;
                    while (mid < right && arr[mid] == arr[mid - 1]) {
                        mid++;
                    }
                    while (mid < right && arr[right] == arr[right + 1]) {
                        right--;
                    }
                }
                else if (sum < 0) {
                    mid++;
                }
                else {
                    right--;
                }
            }
        }
        System.out.println(count);
    }
}
