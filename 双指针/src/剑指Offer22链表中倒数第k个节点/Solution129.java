package 剑指Offer22链表中倒数第k个节点;

/**
 * 输入一个链表，输出该链表中倒数第k个节点。为了符合大多数人的习惯，本题从1开始计数，即链表的尾节点是倒数第1个节点。
 *
 * 例如，一个链表有 6 个节点，从头节点开始，它们的值依次是 1、2、3、4、5、6。这个链表的倒数第 3 个节点是值为 4 的节点。
 *
 * 示例1：
 * 给定一个链表: 1->2->3->4->5, 和 k = 2.
 *
 * 返回链表 4->5.
 *
 *
 *
 * @author Garden
 * @date: 2023/4/8 11:12
 */
public class Solution129 {

    public ListNode getKthFromEnd(ListNode head, int k) {
        // 使用快慢指针，快指针走k步后与慢指针同步走，快指针到终点时慢指针位置即为倒数k的位置
        ListNode front = head;
        ListNode behind = head;
        while (front != null && k > 0) {
            front = front.next;
            k--;
        }
        while (front != null) {
            front = front.next;
            behind = behind.next;
        }
        return behind;
    }

}
