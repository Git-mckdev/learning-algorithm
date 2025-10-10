package bruteforce;

public class BruteForceSolution1 {

    public int solution(int[][] sizes) {
        int maxW = 0;
        int maxH = 0;

        // 1번 방법 (라이브러리 O, 2번 방법으로 대체 가능)
        for (int[] size : sizes) {
            int w = Math.max(size[0], size[1]);
            int h = Math.min(size[0], size[1]);

            maxW = Math.max(maxW, w);
            maxH = Math.max(maxH, h);
        }

        // 2번 방법 (라이브러리 X, 1번 방법으로 대체 가능)
        // for (int[] size : sizes) {
        //     if (size[0] < size[1]) {
        //         int temp = size[0];

        //         size[0] = size[1];
        //         size[1] = temp;
        //     }
        // }

        // for (int[] size : sizes) {
        //     if (maxW < size[0]) {
        //         maxW = size[0];
        //     }

        //     if (maxH < size[1]) {
        //         maxH = size[1];
        //     }
        // }

        return (maxW * maxH);
    }

    public static void main(String[] args) {
        int[][] sizes = {{60, 50}, {30, 70}, {60, 30}, {80, 40}};

        System.out.println(new BruteForceSolution1().solution(sizes));
    }
}