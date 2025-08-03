import java.util.ArrayList;
import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        //problem #1:
        System.out.println("Problem #1: ");
        int[] nums = {4,1,6,5,8};
        Integer[] integerArray = new Integer[nums.length];
        for (int i = 0; i < nums.length; i++) {
            integerArray[i] = nums[i];
        }

        int[] res = TwoSums.twoSum(integerArray,9);
        System.out.println(res[0]);
        System.out.println(res[1]);

        //problem #2:
        System.out.println("Problem #2");

        int[] nums1 = {1,1,1,4,5,5,6,6};
        int numOfUniqueElements = removeDuplicates.removeDuplicates(nums1);
        System.out.println("number of the unique elements in the array: "+numOfUniqueElements);

        //problem #3
        System.out.println("Problem #3");
        int val = 5;
        int number = RemoveElements.removeElement(nums1,val);
        System.out.println("number of elements don't equal value in nums: "+number);

        //problem #4
        System.out.println("Problem #4");
        int[] nums2 = {4,5,6,7,8,9,66};
        System.out.println(SearchInsertPosition.searchInsert(nums2,66));

        //problem #5
        System.out.println("Problem #5");
        int[] nums3 = {1, 2, 3, 0, 0, 0};
        int m = 3;

        int[] nums4 = {2, 5, 6};
        int n = 3;

        MergeSortedArray.merge(nums3, m, nums4, n);

        System.out.print("Merged nums3: ");
        for (int i=0;i<nums3.length;i++){
            System.out.print(nums3[i] + " ");
        }
    }

}