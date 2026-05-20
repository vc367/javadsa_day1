// sum of elements
public class SumElements {
    public static int solution(int[] arr) {
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        return sum;
    }
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int result = solution(arr);
        System.out.println("The sum of the elements in the array is: " + result);
    }
}
