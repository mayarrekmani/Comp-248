public class Lecture {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3};
        change(nums);
        System.out.println(nums[1]);
    }
    public static void change(int[] arr) {
        int[] arr2 = arr;
        arr2[1] = 99;
    }
}






