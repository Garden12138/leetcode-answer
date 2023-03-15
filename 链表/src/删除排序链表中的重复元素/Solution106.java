package 删除排序链表中的重复元素;

/**
 * 给定一个已排序的链表的头head，删除所有重复的元素，使每个元素只出现一次。返回已排序的链表。
 * 示例1：
 * 输入：head = [1,1,2]
 * 输出：[1,2]
 * <p>
 * 示例2：
 * 输入：head = [1,1,2,3,3]
 * 输出：[1,2,3]
 * <p>
 * 提示：
 * 链表中节点数目在范围[0, 300]内
 * -100 <= Node.val <= 100
 * 题目数据保证链表已经按升序 排列
 *
 * @author Garden
 * @date: 2023/3/15 20:54
 */
public class Solution106 {

    public ListNode deleteDuplicates(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        ListNode n1 = head;
        ListNode n2 = head.next;
        while (n2 != null) {
            if (n1.val != n2.val) {
                // 删除重复节点或重新连接节点，移动n1
                n1.next = n2;
                n1 = n2;
            }
            n2 = n2.next;
            if (n2 == null) {
                n1.next = n2;
            }
        }
        return head;
    }

}
