package 数组的相对排序;

/**
 * 给你两个数组，arr1 和 arr2，arr2 中的元素各不相同，arr2 中的每个元素都出现在 arr1 中。
 * <p>
 * 对 arr1 中的元素进行排序，使 arr1 中项的相对顺序和 arr2 中的相对顺序相同。未在 arr2 中出现过的元素需要按照升序放在 arr1 的末尾。
 * <p>
 * 示例1：
 * 输入：arr1 = [2,3,1,3,2,4,6,7,9,2,19], arr2 = [2,1,4,3,9,6]
 * 输出：[2,2,2,1,4,3,3,9,6,7,19]
 * <p>
 * 示例2：
 * 输入：arr1 = [28,6,22,8,44,17], arr2 = [22,28,8,6]
 * 输出：[22,28,8,6,17,44]
 * <p>
 * 提示：
 * 1 <= arr1.length, arr2.length <= 1000
 * 0 <= arr1[i], arr2[i] <= 1000
 * arr2 中的元素 arr2[i]  各不相同
 * arr2 中的每个元素 arr2[i] 都出现在 arr1 中
 *
 * @author Garden
 * @date: 2023/11/2 15:51
 */
public class Solution320 {

    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        int[] arr = new int[1001];
        for (int e : arr1) {
            arr[e]++;
        }
        int index = 0;
        for (int e : arr2) {
            int count = arr[e];
            for (int i = 0; i < count; i++) {
                arr1[index++] = e;
            }
            arr[e] = 0;
        }
        for (int i = 0; i < arr.length; i++) {
            int count = arr[i];
            if (count > 0) {
                for (int j = 0; j < count; j++) {
                    arr1[index++] = i;
                }
            }
        }
        return arr1;
    }

    public static void main(String[] args) {
        Solution320 solution320 = new Solution320();
        System.out.println(solution320.relativeSortArray(new int[]{2, 3, 1, 3, 2, 4, 6, 7, 9, 2, 19}, new int[]{2, 1, 4, 3, 9, 6}));
    }

}
