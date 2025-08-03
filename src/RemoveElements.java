public class RemoveElements {

    public static int removeElement(int[] nums, int val) {
        int indexOfVal = 0;
        for(int i=0;i<nums.length;i++){
            if(nums[i] != val){
                nums[indexOfVal] = nums[i];
                indexOfVal++;
            }
        }
        for(int i=0;i<indexOfVal;i++){
            System.out.println(nums[i]);
        }
        return indexOfVal;
    }
}
