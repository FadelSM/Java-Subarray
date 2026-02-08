import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read array size
        int n = sc.nextInt();

        // Read array elements
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        sc.close();

        int negativeCount = 0;

        // Generate all subarrays
        for (int start = 0; start < n; start++) {
            int sum = 0; // sum of current subarray
            for (int end = start; end < n; end++) {
                sum += arr[end]; // add current element to subarray sum
                if (sum < 0) {
                    negativeCount++; // count if sum is negative
                }
            }
        }

        // Print the number of negative subarrays
        System.out.println(negativeCount);
    }
}
