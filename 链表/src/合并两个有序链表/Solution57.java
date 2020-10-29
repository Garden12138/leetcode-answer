package 合并两个有序链表;

/**
 * 将两个升序链表合并为一个新的 升序 链表并返回。新链表是通过拼接给定的两个链表的所有节点组成的。
 *
 * 示例：
 * 输入：1->2->4, 1->3->4
 * 输出：1->1->2->3->4->4
 *
 * Created by Garden on 2020/10/29.
 */
public class Solution57 {

    public ListNode mergeTwoLists(ListNode l1, ListNode l2) {
        //创建伪头节点，指向合并链表
        ListNode head = new ListNode(0);
        //声明合并链表当前节点
        ListNode curNode = head;
        //遍历两个升序链表，当其中当前节点为空时，跳出循环
        while (null != l1 && null != l2) {
            //对比两个升序链表当前节点值，取小的一方拼接至合并链表
            if (l1.val < l2.val) {
                curNode.next = l1;
                l1 = l1.next;
            }else {
                curNode.next = l2;
                l2 = l2.next;
            }
            curNode = curNode.next;
        }
        //将升序链表当前节点非空部分拼接至合并链表
        curNode.next = null != l1 ? l1 : l2;
        //返回合并链表
        return head.next;
    }

}
