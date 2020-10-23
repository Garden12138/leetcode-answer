package 删除链表的倒数第N个节点;

/** 给定一个链表，删除链表的倒数第 n 个节点，并且返回链表的头结点。
 *
 * 示例：
 * 给定一个链表: 1->2->3->4->5, 和 n = 2.
 * 当删除了倒数第二个节点后，链表变为 1->2->3->5.
 *
 * 说明：
 * 给定的 n 保证是有效的。
 *
 * Created by Garden on 2020/10/23.
 */
public class Solution52 {

    public ListNode removeNthFromEnd(ListNode head, int n) {
        //判空
        if (null == head) {
            return null;
        }

        //构建伪头部
        ListNode beginNode = new ListNode(0,head);

        //计算需删除节点索引
        int deleteIndex = getSize(head) - n;

        //遍历链表，查找需删除节点的前一节点，更新next。
        ListNode preNode = beginNode;
        for (int i = 0; i < deleteIndex; i++) {
            preNode = preNode.next;
        }
        preNode.next = preNode.next.next;

        return beginNode.next;
    }

    public int getSize(ListNode head){
        //计算链表长度
        ListNode currNode = head;
        int size = 0;
        while (null != currNode) {
            size++;
            currNode = currNode.next;
        }
        return size;
    }

}




