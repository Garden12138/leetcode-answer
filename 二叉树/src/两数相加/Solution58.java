package 两数相加;

/**
 * 给出两个 非空 的链表用来表示两个非负的整数。其中，它们各自的位数是按照 逆序 的方式存储的，并且它们的每个节点只能存储 一位 数字。
 * 如果，我们将这两个数相加起来，则会返回一个新的链表来表示它们的和。
 * 您可以假设除了数字 0 之外，这两个数都不会以 0 开头。
 *
 * 示例：
 * 输入：(2 -> 4 -> 3) + (5 -> 6 -> 4)
 * 输出：7 -> 0 -> 8
 * 原因：342 + 465 = 807
 *
 * Created by Garden on 2020/10/30.
 */
public class Solution58 {

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        //创建伪头节点，指向相加和链表
        ListNode head = new ListNode(0);
        //声明相加和链表当前节点，用于偏移构建链表
        ListNode curNode = head;
        //声明进位值，用于表示两个链表当前节点相加之后前前一位进位的值
        int addVal = 0;
        //循环遍历两个链表
        while (null != l1 && null != l2) {
            int val = l1.val + l2.val + addVal;
            if (val >= 10) {
                val = val - 10;
                addVal = 1;
            }else {
                addVal = 0;
            }
            ListNode newNode = new ListNode(val);
            curNode.next = newNode;
            curNode = curNode.next;
            l1 = l1.next;
            l2 = l2.next;
        }
        //不存在非空部分且进位值不为0
        if (null == l1 && null == l2 && addVal != 0) {
            ListNode newNode = new ListNode(addVal);
            curNode.next = newNode;
            curNode = curNode.next;
            return head.next;
        }

        //将两个链表中当前节点存在非空部分拼接至相加和链表并根据进位值继续计算
        curNode.next = null != l1 ? l1 : l2;
        curNode = curNode.next;
        while (null != curNode) {
            int val = curNode.val + addVal;
            if (val >= 10) {
                val = val - 10;
                addVal = 1;
            }else {
                addVal = 0;
            }
            curNode.val = val;
            if (null == curNode.next && addVal != 0) {
                ListNode newNode = new ListNode(addVal);
                curNode.next = newNode;
                addVal = 0;
            }
            curNode = curNode.next;
        }
        return head.next;
    }
}
