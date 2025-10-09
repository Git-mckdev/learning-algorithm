package stack;

import java.util.Arrays;
import java.util.Stack;

public class StackSolution1 {

    public int[] solution(int[] arr) {
        Stack<Integer> stack = new Stack<>();

        for (int num : arr) {
            if (stack.isEmpty() || stack.peek() != num) {
                stack.push(num);
            }
        }

        // 1번 방법 (속도 빠름, 2번 방법으로 대체 가능)
        int size = stack.size();
        int[] answer = new int[size];
        for (int i = (size - 1); i >= 0; i--) {
            answer[i] = stack.pop();
        }

        return answer;

        // 2번 방법 (가독성 좋음, 1번 방법으로 대체 가능)
        // return stack.stream().mapToInt(i -> i).toArray();
    }

    public static void main(String[] args) throws Exception {
        int[] arr = {1, 1, 3, 3, 0, 1, 1};

        System.out.println(Arrays.toString(new StackSolution1().solution(arr)));
    }
}