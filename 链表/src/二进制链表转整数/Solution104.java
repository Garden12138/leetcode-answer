package 二进制链表转整数;

import java.util.ArrayList;
import java.util.List;

/**
 * 给你一个单链表的引用结点head。链表中每个结点的值不是 0 就是 1。已知此链表是一个整数数字的二进制表示形式。
 * 请你返回该链表所表示数字的 十进制值 。
 *
 * 示例1：
 * 输入：head = [1,0,1]
 * 输出：5
 * 解释：二进制数 (101) 转化为十进制数 (5)
 *
 * 示例2：
 * 输入：head = [0]
 * 输出：0
 *
 * 示例3：
 * 输入：head = [1]
 * 输出：1
 *
 * 示例4：
 * 输入：head = [1,0,0,1,0,0,1,1,1,0,0,0,0,0,0]
 * 输出：18880
 *
 * 示例5：
 * 输入：head = [0,0]
 * 输出：0
 *
 * 提示：
 * 链表不为空。
 * 链表的结点总数不超过30。
 * 每个结点的值不是0就是1。
 *
 * @author Garden
 * @date: 2023/3/13 21:09
 */
public class Solution104 {

    public int getDecimalValue(ListNode head) {
        int sum = 0;
        int index = 0;
        List<Integer> indexList = new ArrayList<>();
        while (head != null) {
            int val = head.val;
            if (val == 1) {
                indexList.add(index);
            }
            index++;
            head = head.next;
        }
        for (int i = 0; i < indexList.size(); i++) {
            sum += Math.pow(2, index - indexList.get(i) - 1);
        }
        return sum;
    }

}
