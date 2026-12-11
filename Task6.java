public class Task6 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 1, 4, 1};
        int max = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = arr.length - 1; j > i; j--) {
                if (arr[i] == arr[j]) {
                    int distance = j - i;
                    if (distance > max) {
                        max = distance;
                    }
                    break;
                }
            }
        }
        System.out.println(max);
    }
}
   