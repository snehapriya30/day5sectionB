public class Task2 {
    public static void main(String[] args) {
        int[] arr = {10, 22, 28, 29, 30, 40};
        int k = 54;
        int minDiff = Integer.MAX_VALUE;
        int first = 0;
        int second = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                int sum = arr[i] + arr[j];
                int diff = Math.abs(k - sum);
                if (diff < minDiff) {
                    minDiff = diff;
                    first = arr[i];
                    second = arr[j];
                }
            }
        }
        System.out.println(first + " + " + second
                        + " = " + (first + second));
    }
}
