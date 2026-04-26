import java.util.HashMap;
/**
 * This is the class for the Two Sum
 * We are going to use HashMap to make the time complexity O(n)* worst cse.
 */
public class twoSum {

    /**
     * This is the method for the two sum
     * @param nums for the array of numbers
     * @param target for the target number
     * @return the two numbers that add up to the target
     */
    public int[] twoSum(int[] nums, int target) {


        HashMap<Integer, Integer> seen = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];

            if (seen.containsKey(complement)) {
                return new int[] {seen.get(complement), i};
            }
            seen.put(nums[i], i);
        }

        // If no solution, then throw an exception
        throw new IllegalArgumentException("No Solution Found");
    }

    /**
     * This is the main method for the class
     * @author Nathan MIHINDU
     */
    public static void main(String[] args) {
        twoSum solution = new twoSum();
        int[] results = solution.twoSum(new int[] {4, 7, 11, 15, 24, 45, 3, 4, 6, 7, 2, 3, 6, 3}, 9);
        System.out.println("[" + results[0] + ", " + results[1] + "]");
    }
}