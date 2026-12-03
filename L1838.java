import java.util.Arrays;

public class L1838 {
    public static int maxFrequency(int[] nums, int k) {
        int max = 0;
        Arrays.sort(nums);
        for(int i = 0; i < nums.length; i++){
            int sum = 0;
            for(int j = i; j<nums.length; j++){
                sum = sum + nums[j];
                int total = nums[j] * (j-i+1);
                int x = total - sum;
                if(x > k){
                    break;
                }
                max = Math.max(max, j-i+1);
            }
        }
        return max;
    }
    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 4};
        int k = 5;
        System.out.println(maxFrequency(nums, k));
    }
}
