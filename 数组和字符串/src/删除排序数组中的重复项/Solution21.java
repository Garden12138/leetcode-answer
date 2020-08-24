package 删除排序数组中的重复项;

/**
 * 给定一个排序数组，你需要在 原地 删除重复出现的元素，使得每个元素只出现一次，返回移除后数组的新长度。
 * 不要使用额外的数组空间，你必须在 原地 修改输入数组 并在使用 O(1) 额外空间的条件下完成。
 *
 * 示例：
 * 给定 nums = [0,0,1,1,1,2,2,3,3,4],
 * 函数应该返回新的长度 5, 并且原数组 nums 的前五个元素被修改为 0, 1, 2, 3, 4。
 * 你不需要考虑数组中超出新长度后面的元素。
 *
 * Created by Garden on 2020/8/24.
 */
public class Solution21 {

    public int removeDuplicates(int[] nums) {
        //使用快慢指针循环遍历，快指针每次移动一位，当快指针指向元素与慢指针指向元素不同时，慢指针移动一位，替换慢指针元素
        //最后返回慢指针下标 + 1
        if (nums.length == 0) {
            return 0;
        }
        int fastpoint = 0, slowpoint = 0;
        while (fastpoint < nums.length) {
            if (nums[fastpoint] != nums[slowpoint]){
                slowpoint++;
                nums[slowpoint] = nums[fastpoint];
            }
            fastpoint++;
        }
        return slowpoint == 0 ? 1 : slowpoint + 1;
    }

    public static void main(String[] args) {
        Solution21 solution21 = new Solution21();
        System.err.println(solution21.removeDuplicates(new int[]{1,1}));
    }
}
