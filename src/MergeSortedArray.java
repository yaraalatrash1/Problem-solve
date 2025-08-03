public class MergeSortedArray {

    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        int lastIndex = n+m-1;
        int n1 = m-1 ;
        int n2 = n-1;

        while (n1>-1 && n2>-1){
            if(nums1[n1] > nums2[n2]){
                nums1[lastIndex] = nums1[n1];
                n1--;
            }
            else if(nums2[n2]>=nums1[n1]){
                nums1[lastIndex] = nums2[n2];
                n2--;
            }
            lastIndex--;
        }

        while(n2>-1){
            nums1[lastIndex] = nums2[n2];
            n2--;
            lastIndex--;
        }
    }

}
