package 三个数的最大乘积;

import java.util.Arrays;

/**
 * 给你一个整型数组 nums ，在数组中找出由三个数组成的最大乘积，并输出这个乘积。
 * <p>
 * 示例1：
 * 输入：nums = [1,2,3]
 * 输出：6
 * <p>
 * 示例2：
 * 输入：nums = [1,2,3,4]
 * 输出：24
 * <p>
 * 示例3：
 * 输入：nums = [-1,-2,-3]
 * 输出：-6
 * <p>
 * 提示：
 * 3 <= nums.length <= 104
 * -1000 <= nums[i] <= 1000
 *
 * @author Garden
 * @date: 2023/10/17 09:42
 */
public class Solution304 {

    public int maximumProduct(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        int a1 = nums[n - 1] * nums[n - 2] * nums[n -3];
        if (nums[0] < 0 && nums[1] < 0 && nums[n - 1] > 0) {
            int a2 = nums[0] * nums[1] * nums[n - 1];
            return a2 > a1 ? a2 : a1;
        }
        return a1;
    }

    public static void main(String[] args) {
        Solution304 solution304 = new Solution304();
        System.out.println(solution304.maximumProduct(new int[]{-100, -98, -1, 2, 3, 4}));
        System.out.println(solution304.maximumProduct(new int[]{1, 2, 3}));
        System.out.println(solution304.maximumProduct(new int[]{1, 2, 3, 4}));
        System.out.println(solution304.maximumProduct(new int[]{-1, -2, -3}));
        System.out.println(solution304.maximumProduct(new int[]{-710,-107,-851,657,-14,-859,278,-182,-749,718,-640,127,-930,-462,694,969,143,309,904,-651,160,451,-159,-316,844,-60,611,-169,-73,721,-902,338,-20,-890,-819,-644,107,404,150,-219,459,-324,-385,-118,-307,993,202,-147,62,-94,-976,-329,689,870,532,-686,371,-850,-186,87,878,989,-822,-350,-948,-412,161,-88,-509,836,-207,-60,771,516,-287,-366,-512,509,904,-459,683,-563,-766,-837,-333,93,893,303,908,532,-206,990,280,826,-13,115,-732,525,-939,-787}));
    }

}
