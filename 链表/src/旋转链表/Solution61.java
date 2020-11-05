package 旋转链表;

/**
 * 给定一个链表，旋转链表，将链表每个节点向右移动 k 个位置，其中 k 是非负数。
 *
 * 示例1：
 * 输入: 1->2->3->4->5->NULL, k = 2
 * 输出: 4->5->1->2->3->NULL
 * 解释:
 * 向右旋转 1 步: 5->1->2->3->4->NULL
 * 向右旋转 2 步: 4->5->1->2->3->NULL
 *
 * 示例2：
 * 输入: 0->1->2->NULL, k = 4
 * 输出: 2->0->1->NULL
 * 解释:
 * 向右旋转 1 步: 2->0->1->NULL
 * 向右旋转 2 步: 1->2->0->NULL
 * 向右旋转 3 步: 0->1->2->NULL
 * 向右旋转 4 步: 2->0->1->NULL
 *
 * Created by Garden on 2020-11-05 21:30
 */
public class Solution61 {

    private ListNode preNode;
    private ListNode curNode;

    public ListNode rotateRight(ListNode head, int k) {
        //判空或无偏移
        if (null == head || 0 == k || (null == head.next && k == 1)) {
            return head;
        }
        //声明伪头节点
        ListNode firstNode = new ListNode(0);
        firstNode.next = head;
        //声明当前节点及其前一节点
        preNode = firstNode;
        curNode = head;
        movePreAndCurNode();
        //旋转
        for (int i = 0; i < k; i++) {
            curNode.next = firstNode.next;
            firstNode.next = curNode;
            preNode.next = null;
            preNode = firstNode;
            curNode = preNode.next;
            movePreAndCurNode();
        }
        return firstNode.next;
    }

    public void movePreAndCurNode() {
        //将当前节点指向最后一个节点，当前节点前一节点指向最后第二个节点
        while (null != curNode.next) {
            preNode = curNode;
            curNode = curNode.next;
        }
    }

}
