import java.util.HashMap;

/**
 * This is the sum of two in an array done
 * using Hashmap
 */
public class sumOfTwo {
    
    /**
     * This method will return the indices of the two numbers that add up to the target
     * @param nums
     * @param target
     * @return the indices of the two numbers that add up to the target
     */
    public int [] twoSum(int[] nums, int target) {
        // Create a hashmap to store the numbers
        HashMap<Integer, Integer> map = new HashMap<>();

        // Loop throgh the array
        for (int i = 0; i < nums.length; i++) {
            // Calculate the complement
            int complement = target - nums[i];

            // Check if we have seen the complement before
            if (map.containsKey(complement)) {
                return new int [] {map.get(complement), i};
            }

            // Store current number and its index in the hashmap
            map.put(nums[i], i);

        }

        return new int [] {};
    }
    
}

// This is the second solution without using hashmap

// class Solution {
//     public int [] twoSum(int[] nums, int target) {
//         for (int i = 0; i < nums.length; i++) {
//             for (int j = i + 1; j < nums.length; j++) {
//                 if (nums[i] + nums[j] == target) {
//                     return new int [] {i, j};
//                 }
//             }
//         }
//         return new int [] {};
//     }
// }
