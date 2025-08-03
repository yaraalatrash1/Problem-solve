public class removeDuplicates {
    public static int removeDuplicates(int[] nums) {
        int lastChangedIndex = 1;
        for(int i=0;i<nums.length;i++){
            if(nums[lastChangedIndex-1] != nums[i]) {
                nums[lastChangedIndex] = nums[i];
                lastChangedIndex++;
            }
        }
        for(int i=0;i<nums.length;i++){
            System.out.println(nums[i]);
        }

        return lastChangedIndex;
    }
}
