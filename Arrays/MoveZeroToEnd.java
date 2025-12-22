import java.util.Arrays;

public class MoveZero {

    public static void main(String[] args) {
        int[] nums = {0, 1, 0, 3, 12};

        moveZerosToEnd(nums);

        System.out.println(Arrays.toString(nums));
    }

    private static void moveZerosToEnd(int[] nums) {
        int insertIndex = 0;

        // Step 1: Move all non-zero elements forward
        for (int num : nums) {
            if (num != 0) {
                nums[insertIndex++] = num;
            }
        }

        // Step 2: Fill the remaining positions with zeros
        while (insertIndex < nums.length) {
            nums[insertIndex++] = 0;
        }
    }
}
