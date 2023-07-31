package 重排链表;

import java.util.Stack;

/**
 * 给定一个单链表 L 的头节点 head ，单链表 L 表示为：
 * L0 → L1 → … → Ln - 1 → Ln
 *
 * 请将其重新排列后变为：
 * L0 → Ln → L1 → Ln - 1 → L2 → Ln - 2 → …
 *
 * 不能只是单纯的改变节点内部的值，而是需要实际的进行节点交换。
 *
 * 示例1：
 * 输入：head = [1,2,3,4]
 * 输出：[1,4,2,3]
 *
 * 示例2：
 * 输入：head = [1,2,3,4,5]
 * 输出：[1,5,2,4,3]
 *
 * 提示：
 * 链表的长度范围为 [1, 5 * 104]
 * 1 <= node.val <= 1000
 *
 */
public class Solution244 {

    public void reorderList(ListNode head) {
        // 使用快慢指针定位链表中间位置
        ListNode s = head, f = head;
        while (f.next != null && f.next.next != null) {
            s = s.next;
            f = f.next.next;
        }
        ListNode cur = s.next;
        s.next = null;
        // 将链表中间位置反转
        ListNode pre = null;
        while (cur != null) {
            ListNode t = cur.next;
            cur.next = pre;
            pre = cur;
            cur = t;
        }
        // 将中间位置前的链表与中间位置后反转的链表进行合并
        cur = head;
        while (pre != null) {
            ListNode t = pre.next;
            pre.next = cur.next;
            cur.next = pre;
            cur = pre.next;
            pre = t;
        }
    }

    public static void main(String[] args) {
        ListNode n1 = new ListNode();
        n1.val = 1;
        ListNode n2 = new ListNode();
        n2.val = 2;
        ListNode n3 = new ListNode();
        n3.val = 3;
        ListNode n4 = new ListNode();
        n4.val = 4;
        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        Solution244 solution244 = new Solution244();
        solution244.reorderList(n1);
    }

}
