package 剑指Offer25合并两个排序的链表;

/**
 * 输入两个递增排序的链表，合并这两个链表并使新链表中的节点仍然是递增排序的。
 *
 * 示例：
 * 输入：1->2->4, 1->3->4
 * 输出：1->1->2->3->4->4
 *
 * 限制：
 * 0 <= 链表长度 <= 1000
 *
 * @author Garden
 * @date: 2023/3/17 21:53
 */
public class Solution107 {

    public ListNode mergeTwoLists(ListNode l1, ListNode l2) {
        // 特殊情况
        if (l1 == null && l2 == null) {
            return l1;
        }
        if (l1 == null) {
            return l2;
        }
        if (l2 == null) {
            return l1;
        }
        // 首节点较小的作为主链表，首节点较大的作为匹配链表
        ListNode n1 = null;
        ListNode n2 = null;
        if (l1.val <= l2.val) {
            n1 = l1;
            n2 = l2;
        } else {
            n1 = l2;
            n2 = l1;
        }
        l1 = n1;
        // 匹配
        ListNode n2Next = null;
        while (n2 != null) {
            ListNode n1Next = n1.next;
            if (n1Next != null) {
                if (n1.val <= n2.val && n2.val <= n1Next.val) {
                    // n2节点链接至n1节点
                    n1.next = n2;
                    n2Next = n2.next;
                    n2.next = n1Next;
                    n1 = n1.next;
                    n2 = n2Next;
                } else {
                    n1 = n1.next;
                }
            } else {
                n1.next = n2;
                break;
            }
        }
        return l1;
    }

}
