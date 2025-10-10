package greedy;

import java.util.Arrays;

public class GreedySolution1 {

    public int solution(int n, int[] lost, int[] reserve) {
        int canAttend = (n - lost.length);

        Arrays.sort(lost);
        Arrays.sort(reserve);

        int lLen = lost.length;
        int rLen = reserve.length;
        for (int i = 0; i < lLen; i++) {
            for (int j = 0; j < rLen; j++) {
                if (lost[i] == reserve[j]) {
                    lost[i] = -1;
                    reserve[j] = -1;

                    canAttend++;

                    break;
                }
            }
        }

        for (int i = 0; i < lLen; i++) {
            if (lost[i] == -1) {
                continue;
            }

            int prev = (lost[i] - 1);
            int next = (lost[i] + 1);

            for (int j = 0; j < rLen; j++) {
                if (reserve[j] == -1) {
                    continue;
                }

                if (prev == reserve[j] || next == reserve[j]) {
                    reserve[j] = -1;

                    canAttend++;

                    break;
                }
            }
        }

        return canAttend;
    }

    public static void main(String[] args) {
        int n = 5;
        int[] lost = {2, 4};
        int[] reserve = {1, 3, 5};

        System.out.println(new GreedySolution1().solution(n, lost, reserve));
    }
}