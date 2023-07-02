package 两数相加;

/**
 *
 * 给你两个 非空 的链表，表示两个非负的整数。它们每位数字都是按照 逆序 的方式存储的，并且每个节点只能存储 一位 数字。
 *
 * 请你将两个数相加，并以相同形式返回一个表示和的链表。
 *
 * 你可以假设除了数字 0 之外，这两个数都不会以 0 开头。
 *
 * 示例1：
 * 输入：l1 = [2,4,3], l2 = [5,6,4]
 * 输出：[7,0,8]
 * 解释：342 + 465 = 807.
 *
 * 示例2：
 * 输入：l1 = [0], l2 = [0]
 * 输出：[0]
 *
 * 示例3：
 * 输入：l1 = [9,9,9,9,9,9,9], l2 = [9,9,9,9]
 * 输出：[8,9,9,9,0,0,0,1]
 *
 * 提示：
 * 每个链表中的节点数在范围 [1, 100] 内
 * 0 <= Node.val <= 9
 * 题目数据保证列表表示的数字不含前导零
 *
 * @author Garden
 * @date: 2023/7/2 16:11
 */
public class Solution214 {

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode root = new ListNode(), ans = root;
        int last = 0;
        while (l1 != null && l2 != null) {
            int sum = l1.val + l2.val;
            if (last != 0) {
                sum += last;
                last = 0;
            }
            if (sum >= 10) {
                sum %= 10;
                last = 1;
            }
            ListNode node = new ListNode(sum);
            root.next = node;
            root = root.next;
            l1 = l1.next;
            l2 = l2.next;
        }
        while (l1 != null && l2 == null) {
            int sum = l1.val;
            if (last != 0) {
                sum += last;
                last = 0;
            }
            if (sum >= 10) {
                sum %= 10;
                last = 1;
            }
            ListNode node = new ListNode(sum);
            root.next = node;
            root = root.next;
            l1 = l1.next;
        }
        while (l1 == null && l2 != null) {
            int sum = l2.val;
            if (last != 0) {
                sum += last;
                last = 0;
            }
            if (sum >= 10) {
                sum %= 10;
                last = 1;
            }
            ListNode node = new ListNode(sum);
            root.next = node;
            root = root.next;
            l2 = l2.next;
        }
        if (last != 0) {
            ListNode node = new ListNode(last);
            root.next = node;
        }
        return ans.next;
    }

}
