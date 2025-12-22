public class RemoveDuplicates {

    public static void main(String[] args) {

        int[] nums = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};

        int k = removeDuplicates(nums);

        System.out.println(k);
    }

    private static int removeDuplicates(int[] nums) {
        if (nums.length == 0) return 0;

        int writeIndex = 1; // slow pointer

        for (int i = 1; i < nums.length; i++) { // fast pointer
            if (nums[i] != nums[writeIndex - 1]) {
                nums[writeIndex++] = nums[i];
            }
        }
        return writeIndex;
    }
}
