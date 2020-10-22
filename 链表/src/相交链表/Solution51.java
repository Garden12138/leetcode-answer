package 相交链表;

/**
 * 编写一个程序，找到两个单链表相交的起始节点。
 * Created by Garden on 2020/10/22.
 */
public class Solution51 {

    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        //判空
        if (null == headA || null == headB) {
            return null;
        }
        //初始化链表A,B的起始位置
        ListNode nodeA = headA;
        ListNode nodeB = headB;

        //链表A,B皆从链表头开始遍历，偏移量为1
        while (nodeA != nodeB) {
            //链表A,B节点偏移
            // 若链表A，B到达链表尾，则交换链表，继续从头开始遍历
            // 若链表A，B未到达链表尾，则继续偏移
            nodeA = null == nodeA ? headB : nodeA.next;
            nodeB = null == nodeB ? headA : nodeB.next;
        }
        //链表A,B相交或链表A,B不相交（链表A,B在第二次遍历时同时到达链尾，null== null）
        return nodeA;
    }

}
