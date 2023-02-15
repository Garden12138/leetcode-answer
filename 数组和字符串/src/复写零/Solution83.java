package 复写零;

/**
 * 给你一个长度固定的整数数组 arr ，请你将该数组中出现的每个零都复写一遍，并将其余的元素向右平移。
 * 注意：请不要在超过该数组长度的位置写入元素。请对输入的数组 就地 进行上述修改，不要从函数返回任何东西。
 * <p>
 * 示例1：
 * 输入：arr = [1,0,2,3,0,4,5,0]
 * 输出：[1,0,0,2,3,0,0,4]
 * 解释：调用函数后，输入的数组将被修改为：[1,0,0,2,3,0,0,4]
 * <p>
 * 示例2：
 * 输入：arr = [1,2,3]
 * 输出：[1,2,3]
 * 解释：调用函数后，输入的数组将被修改为：[1,2,3]
 * <p>
 * 提示：
 * 1 <= arr.length <= 10
 * 0 <= arr[i] <= 9
 *
 * @author Garden
 * @date: 2023/2/15 20:45
 */
public class Solution83 {

    public void duplicateZeros(int[] arr) {
        for (int i = 0; i < arr.length - 1; ) {
            if (arr[i] == 0) {
                // 设置重复零
                int tmp = arr[i + 1];
                arr[i + 1] = 0;
                // 移动零后面元素
                for (int j = i + 2; j < arr.length; j++) {
                    int t = arr[j];
                    arr[j] = tmp;
                    tmp = t;
                }
                i += 2;
            } else {
                i++;
            }
        }
    }

    public static void main(String[] args) {
        int[] arr1 = new int[]{1, 0, 2, 3, 0, 4, 5, 0};
        int[] arr2 = new int[]{1, 2, 3};
        int[] arr3 = new int[]{0, 0, 0, 0, 0, 0, 0};
        int[] arr4 = new int[]{0,4,1,0,0,8,0,0,3};
        Solution83 solution83 = new Solution83();
        solution83.duplicateZeros(arr1);
        solution83.duplicateZeros(arr2);
        solution83.duplicateZeros(arr3);
        solution83.duplicateZeros(arr4);
        System.out.println("示例1");
        for (int i = 0; i < arr1.length; i++) {
            System.out.println(arr1[i]);
        }
        System.out.println("示例2");
        for (int i = 0; i < arr2.length; i++) {
            System.out.println(arr2[i]);
        }
        System.out.println("示例3");
        for (int i = 0; i < arr3.length; i++) {
            System.out.println(arr3[i]);
        }
        System.out.println("示例4");
        for (int i = 0; i < arr4.length; i++) {
            System.out.println(arr4[i]);
        }
    }

}
