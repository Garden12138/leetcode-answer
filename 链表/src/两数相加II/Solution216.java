package 两数相加II;

/**
 *
 * 给你两个 非空 链表来代表两个非负整数。数字最高位位于链表开始位置。它们的每个节点只存储一位数字。将这两数相加会返回一个新的链表。
 *
 * 你可以假设除了数字 0 之外，这两个数字都不会以零开头。
 *
 * 示例1：
 * 输入：l1 = [7,2,4,3], l2 = [5,6,4]
 * 输出：[7,8,0,7]
 *
 * 示例2：
 * 输入：l1 = [2,4,3], l2 = [5,6,4]
 * 输出：[8,0,7]
 *
 * 示例3：
 * 输入：l1 = [0], l2 = [0]
 * 输出：[0]
 *
 * 提示：
 * 链表的长度范围为 [1, 100]
 * 0 <= node.val <= 9
 * 输入数据保证链表代表的数字无前导 0
 *
 * @author Garden
 * @date: 2023/7/3 19:59
 */
public class Solution216 {

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        // 将加数的链表反转，相加结果再次反转
        return reverse(addTwo(reverse(l1), reverse(l2)));
    }

    // 低位数为表头的两数相加
    private ListNode addTwo(ListNode l1, ListNode l2) {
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

    // 翻转链表
    private ListNode reverse(ListNode node) {
        ListNode pre = null;
        ListNode cur = node;
        while (cur != null) {
            ListNode next = cur.next;
            cur.next = pre;
            pre = cur;
            cur = next;
        }
        return pre;
    }

}
