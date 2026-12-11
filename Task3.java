public class Task3 {
    public static void main(String[] args) {
        int[] arr = {3, 2, 7, 10};
        int prev1 = 0;
        int prev2 = 0;
        for (int i = 0; i < arr.length; i++) {
            int include = arr[i] + prev2;
            int exclude = prev1;
            int current = Math.max(include, exclude);
            prev2 = prev1;
            prev1 = current;
        }
        System.out.println(prev1);
    }
}
