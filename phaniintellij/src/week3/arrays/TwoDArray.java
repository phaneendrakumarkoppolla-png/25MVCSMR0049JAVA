package week3.arrays;

public class TwoDArray {
    public static void main(String[] args) {
        int[][] arr={{1,2,3},{4,5,6}};
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.println(arr[i][j]);

            }

        }
        for (int[] nums:arr){
            for (int num:nums){
                System.out.println(num);
            }
            System.out.println();
        }
    }
}
