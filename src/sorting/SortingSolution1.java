package sorting;

import java.util.Arrays;

public class SortingSolution1 {

    public int[] solution(int[] array, int[][] commands) {
        int cLen = commands.length;

        int[] answer = new int[cLen];

        for (int i = 0; i < cLen; i++) {
            int startIdx = commands[i][0];
            int endIdx = commands[i][1];
            int needIndex = commands[i][2];

            // 1번 방법 (라이브러리 O, 2번 방법으로 대체 가능)
            int[] tempArray = Arrays.copyOfRange(array, (startIdx - 1), endIdx);
            
            Arrays.sort(tempArray);

            // 2번 방법 (라이브러리 X, 1번 방법으로 대체 가능)
            // int len = (endIdx - startIdx + 1);
            // int[] tempArray = new int[len];

            // for (int j = 0; j < len; j++) {
            //     tempArray[j] = array[(startIdx - 1 + j)];
            // }

            // for (int x = 0; x < (len - 1); x++) {
            //     for (int y = 0; y < (len - 1 - x); y++) {
            //         if (tempArray[y] > tempArray[(y + 1)]) {
            //             int temp = tempArray[y];

            //             tempArray[y] = tempArray[(y + 1)];
            //             tempArray[(y + 1)] = temp;
            //         }
            //     }
            // }

            answer[i] = tempArray[(needIndex - 1)];
        }

        return answer;
    }

    public static void main(String[] args) throws Exception {
        int[] array = {1, 5, 2, 6, 3, 7, 4};
        int[][] commands = {{2, 5, 3}, {4, 4, 1}, {1, 7, 3}};

        System.out.println(Arrays.toString(new SortingSolution1().solution(array, commands)));
    }
}