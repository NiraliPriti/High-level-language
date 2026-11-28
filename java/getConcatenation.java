import java.util.Arrays;
class getConcatenation {
    public static int[] solution (int[] nums){
        int n = nums.length;
        int[] ans = new int[2 * n];


        for (int i = 0; i < n; i++){
            ans[i] = nums[i];
            ans[i + n] = nums[i];
        }
        return ans;

    }

    public static void main(String args[]){
        int[] nums = { 4,3,2,1};
        int[] result = solution(nums);
        System.out.println(Arrays.toString(result));
    }
}