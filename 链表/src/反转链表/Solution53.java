package 反转链表;

/** 反转一个单链表。
 *  示例：
 *
 *  输入: 1->2->3->4->5->NULL
 *  输出: 5->4->3->2->1->NULL
 *
 * Created by Garden on 2020-10-24 15:34
 */
public class Solution53 {

    public ListNode reverseList(ListNode head) {
        //使用迭代，将每个节点移动至链表头部

        //声明虚拟头节点以及当前节点
        ListNode preNode = null;
        ListNode curNode = head;

        //迭代
        while (null != curNode) {
            //暂存下一节点
            ListNode tmpNode = curNode.next;
            //当前节点指向虚拟头节点
            curNode.next = preNode;
            //虚拟节点指向当前节点
            preNode = curNode;
            //偏移当前节点
            curNode = tmpNode;
        }
        return preNode;

    }

}
