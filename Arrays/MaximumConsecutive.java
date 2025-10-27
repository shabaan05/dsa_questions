public class MaximumConsecutive {
    public static int mc(int nums[]){
        int cnt =0;
        int max =0;
        for(int i=0;i<nums.length;i++){
            if(nums[i] == 1){
                cnt++;
                   max  = Math.max(cnt,max);
            }else{
                cnt =0;
            }

        }
        return max;
    }
    public static void main(String[] args) {
        int[] arr = {1,0,0,1,1,1,1,0,0,1,1,1,1,0};
        int ans = mc(arr);
        System.out.println(ans);
    }
}
