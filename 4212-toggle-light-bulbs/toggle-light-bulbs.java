import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        // Track the state of bulbs numbered 1 to 100 (false = off, true = on)
        boolean[] isOn = new boolean[101];
        
        // Toggle the state for each bulb in the input list
        for (int bulb : bulbs) {
            isOn[bulb] = !isOn[bulb];
        }
        
        // Collect all bulbs that remain on in ascending order
        List<Integer> result = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            if (isOn[i]) {
                result.add(i);
            }
        }
        
        return result;
    }
}
