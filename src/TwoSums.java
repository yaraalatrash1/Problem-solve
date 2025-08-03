import java.util.ArrayList;
import java.util.Arrays;

public class TwoSums {

    public static int[] twoSum(Integer[] nums, int target) {
        int[] res = new int[2];
        ArrayList<Integer> numList = new ArrayList<>(Arrays.asList(nums));
        for(int i=0;i<numList.size();i++){
            int cur = numList.get(i);
            int x = target - cur;
            Integer sec = x;
            int indexOfSec = numList.indexOf(sec);
            if(indexOfSec != -1 && indexOfSec != i){
                res[0] = i;
                res[1] = indexOfSec;
                break;
            }
        }
        return res;
    }

}
