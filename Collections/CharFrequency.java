import java.util.HashMap;

public class CharFrequency {
    public static void main(String args[]) {
        String str = "programming";
        HashMap<Character, Integer> freqMap = new HashMap<>();

        for (char c : str.toCharArray()) {
            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1 );
        }

        System.out.println("Character frequency : " + freqMap);
    }
}