import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        List<Integer> nums = new ArrayList<>(List.of(3, 1, 2));
        nums.add(5);
        nums.add(10);
        System.out.println(nums.size());
        System.out.println(nums.get(0));
        int total = 0;
        for (int x : nums) {
            total += x;
        }
        System.out.println(total);
        Map<String, Integer> ages = new HashMap<>(Map.of("Ala", 20, "Ola", 22));
        ages.put("Ela", 19);
        ages.put("Iga", 21);
        System.out.println(ages.get("Ola"));
        System.out.println(ages.containsKey("Ela"));
        System.out.println(ages.size());
    }
}
