package dp;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DPSolution1 {

    public int solution(int n, int number) {
        if (n == number) {
            return 1;
        }

        List<Set<Integer>> dp = new ArrayList<>();

        for (int i = 0; i <= 8; i++) {
            dp.add(new HashSet<>());
        }

        for (int i = 1; i <= 8; i++) {
            int concatenated = Integer.parseInt(String.valueOf(n).repeat(i));

            dp.get(i).add(concatenated);

            for (int j = 1; j < i; j++) {
                Set<Integer> set1 = dp.get(j);
                Set<Integer> set2 = dp.get((i - j));

                for (int x : set1) {
                    for (int y : set2) {
                        dp.get(i).add((x + y));
                        dp.get(i).add((x - y));
                        dp.get(i).add((y - x));
                        dp.get(i).add((x * y));

                        if (y != 0) {
                            dp.get(i).add((x / y));
                        }
                        
                        if (x != 0) {
                            dp.get(i).add((y / x));
                        }
                    }
                }
            }

            if (dp.get(i).contains(number)) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int n = 5;
        int number = 12;

        System.out.println(new DPSolution1().solution(n, number));
    }
}