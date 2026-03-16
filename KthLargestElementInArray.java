package bi_weekly_4;

import java.util.ArrayList;
import java.util.Arrays;

public class KthLargestElementInArray {
	public int findKthLargest(ArrayList<Integer> nums, int k) {

        int offset = 10000;
        int[] freq = new int[20001];

        for (int num : nums) {
            freq[num + offset]++;
        }

        for (int i = 20000; i >= 0; i--) {
            k -= freq[i];
            if (k <= 0) {
                return i - offset;
            }
        }

        return -1;
    }
    public static void main(String[] args) {

    	KthLargestElementInArray obj = new KthLargestElementInArray();

//        ArrayList<Integer> nums = new ArrayList<>(Arrays.asList(3,2,1,5,6,4));
//        int k = 2;
//        System.out.println("Output: " + obj.findKthLargest(nums, k));

        ArrayList<Integer> nums = new ArrayList<>(Arrays.asList(3,2,3,1,2,4,5,5,6));
        int k = 4;
        System.out.println("Output: " + obj.findKthLargest(nums, k));
    }
}
