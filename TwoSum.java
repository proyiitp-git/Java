import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public static int[] findPairIndices(int[] nums, int target) {
        // Map stores: <Element Value, Element Index>
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];

            // Check if the complement was already visited
            if (map.containsKey(complement)) {
                // Return both indices as an array
                return new int[] { map.get(complement), i };
            }

            // Otherwise, store the current number and its index
            map.put(nums[i], i);
        }

        // Return an empty array or {-1, -1} if no pair exists
        return new int[] { -1, -1 };
    }

    public static void main(String[] args) {
        int[] nums = { 7, 2, 11, 15 };
        int target = 9;

        int[] pair = findPairIndices(nums, target);

        // Accessing the returned indices and their values
        if (pair[0] != -1) {
            System.out.println("First Index: " + pair[0] + " (Value: " + nums[pair[0]] + ")");
            System.out.println("Second Index: " + pair[1] + " (Value: " + nums[pair[1]] + ")");
        } else {
            System.out.println("No valid pair found.");
        }
    }
}