public class Task8 {
    public static void main(String[] args) {
        int[] arr = {8, 3, 1, 2};
        int n = arr.length;
        int sum = 0;
        int current = 0;
        for (int i = 0; i < n; i++) {
            sum += arr[i];
            current += i * arr[i];
        }
        int max = current;
        for (int i = 0; i < n; i++) {
            current = current - sum + n * arr[i];
            if (current > max) {
                max = current;
            }
        }
        System.out.println(max);
    }
}
