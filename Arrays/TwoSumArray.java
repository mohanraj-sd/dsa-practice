import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSumArray {

    public static int[] twoSumBrutForce(int[] numbers, int target){
        for(int i = 0; i < numbers.length; i++){
            for(int j = i+1; j < numbers.length; j++){
                if(numbers[i] + numbers[j] == target){
                    return new int[]{numbers[i],numbers[j]};
                }
            }
        }
        return new int[]{};
    }
    

    public static int[] twoSumHashMap(int[] numbers, int target){
        Map<Integer, Integer> tracker = new HashMap<>();
        for(int i = 0; i < numbers.length; i++){
            int complement = target - numbers[i];
            if(tracker.containsKey(complement)){
                return new int[]{complement, numbers[i]};
            }
            tracker.put(numbers[i], i);
        }
        return new int[]{};
    }


    public static void main(String[] args) {
        int[] listOfNumbers = {1, 4, 6, 8, 3};
        int target = 7;
        int[] result = twoSumBrutForce(listOfNumbers, target);

        System.out.println("NUMBERS => " + Arrays.toString(listOfNumbers));

        System.out.println("BRUTE FORCE METHOD");
        if(result.length > 0){
            System.out.println("FOUND => " + result[0] + " + " + result[1] + " = " + target);
        } else {
            System.out.println("Not found");
        }

        System.out.println("HASHMAP METHOD");
        result = twoSumHashMap(listOfNumbers, target);
        if(result.length > 0){
            System.out.println("FOUND => " + result[0] + " + " + result[1] + " = " + target);
        } else {
            System.out.println("Not found");
        }
    }
}
