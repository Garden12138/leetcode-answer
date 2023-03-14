package 剑指Offer18删除链表的节点;

/**
 * 给定单向链表的头指针和一个要删除的节点的值，定义一个函数删除该节点。
 * 返回删除后的链表的头节点。
 * 注意：此题对比原题有改动
 *
 * 示例1：
 * 输入: head = [4,5,1,9], val = 5
 * 输出: [4,1,9]
 * 解释: 给定你链表中值为 5 的第二个节点，那么在调用了你的函数之后，该链表应变为 4 -> 1 -> 9.
 *
 * 示例2：
 * 输入: head = [4,5,1,9], val = 1
 * 输出: [4,5,9]
 * 解释: 给定你链表中值为 1 的第三个节点，那么在调用了你的函数之后，该链表应变为 4 -> 5 -> 9.
 *
 * 说明：
 * 题目保证链表中节点的值互不相同
 * 若使用 C 或 C++ 语言，你不需要 free 或 delete 被删除的节点
 *
 * @author Garden
 * @date: 2023/3/14 20:52
 */
public class Solution105 {

    public ListNode deleteNode(ListNode head, int val) {
        ListNode virtualNode = new ListNode();
        virtualNode.next = head;
        ListNode head2 = head;
        while(head2 != null) {
            if(head2.val == val) {
                if (virtualNode.next == head) {
                    // 删除的节点在头节点
                    head = head2.next;
                } else {
                    // 删除的节点在头节点右边时
                    virtualNode.next = head2.next;
                }
                return head;
            }
            virtualNode = virtualNode.next;
            head2 = head2.next;
        }
        return head;
    }

}
