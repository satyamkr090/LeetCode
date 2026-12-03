import java.util.Arrays;

public class L1838 {
    public static int maxFrequency(int[] nums, int k) {
        int max = 0;
        Arrays.sort(nums);
        long sum = 0;
        int i = 0 , j = 0;

        while (j < nums.length) {
            sum = sum + nums[j];
            while ((long)nums[j] * (j-i+1) - sum > k) {
             sum = sum - nums[i];
             i++;   
            }
            max = Math.max(max, j-i+1);
            j++;
        }
        return max;
    }
    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 4};
        int k = 5;
        System.out.println(maxFrequency(nums, k));
    }
}
