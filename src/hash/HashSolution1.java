package hash;

import java.util.Map;
import java.util.Map.Entry;
import java.util.HashMap;

public class HashSolution1 {

    public String solution(String[] participant, String[] completion) {
        Map<String, Integer> map = new HashMap<>();

        for (String p : participant) {
            map.put(p, map.getOrDefault(p, 0) + 1);
        }

        for (String c : completion) {
            map.put(c, map.get(c) - 1);
        }

        for (Entry<String, Integer> entry : map.entrySet()) {
            if (entry.getValue() != 0) {
                return entry.getKey();
            }
        }

        return null;
    }

    public static void main(String[] args) throws Exception {
        String[] participant = {"M", "C", "K"};
        String[] completion = {"M", "C"};

        System.out.println(new HashSolution1().solution(participant, completion));
    }
}