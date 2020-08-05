package 寻找数组的中心索引;

/**
 * 
给定一个整数类型的数组 nums，请编写一个能够返回数组 “中心索引” 的方法。

我们是这样定义数组 中心索引 的：数组中心索引的左侧所有元素相加的和等于右侧所有元素相加的和。

如果数组不存在中心索引，那么我们应该返回 -1。如果数组有多个中心索引，那么我们应该返回最靠近左边的那一个。

ex:
输入：
nums = [1, 7, 3, 6, 5, 6]
输出：3
 */
class Solution2 {
    public int pivotIndex(int[] nums) {
        if (nums.length == 0) {
            return -1;
        }
        //遍历计算数组总和
        int sum = 0;
        for(int i = 0; i < nums.length; i++) {
            sum += nums[i];
        }
        //根据等式 leftSum = rightSum = sum - nums[i] - leftSum 查找中间索引i
        int leftSum = 0;
        for(int i = 0; i < nums.length; i++) {
            if(leftSum == sum - nums[i] - leftSum){
                //等式成立
                return i;
            }
            leftSum += nums[i];
        }
        //等式不成立
        return -1;
    }
}
