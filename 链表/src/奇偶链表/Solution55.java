package 奇偶链表;

/**
 * 给定一个单链表，把所有的奇数节点和偶数节点分别排在一起。请注意，这里的奇数节点和偶数节点指的是节点编号的奇偶性，而不是节点的值的奇偶性。
 * 请尝试使用原地算法完成。你的算法的空间复杂度应为 O(1)，时间复杂度应为 O(nodes)，nodes 为节点总数。
 *
 * 示例1：
 * 输入: 1->2->3->4->5->NULL
 * 输出: 1->3->5->2->4->NULL
 * 示例2：
 * 输入: 2->1->3->5->6->4->7->NULL
 * 输出: 2->3->6->7->1->5->4->NULL
 *
 * 说明：
 * 应当保持奇数节点和偶数节点的相对顺序。
 * 链表的第一个节点视为奇数节点，第二个节点视为偶数节点，以此类推。
 *
 * Created by Garden on 2020/10/26.
 */
public class Solution55 {

    public ListNode oddEvenList(ListNode head) {
        //判空
        if (null == head) {
            return null;
        }
        //使用哨卫模式循环遍历链表
        ListNode sentinel = new ListNode(0,head);
        ListNode preNode = sentinel,curNode = head;
        //声明偶数存储节点
        ListNode evenNumberNode = new ListNode(0);
        ListNode evenNumberCurNode = evenNumberNode;
        int index = 1;
        while (null != curNode) {
            if (index % 2 == 0) {
                //偶数
                preNode.next = curNode.next;
                evenNumberCurNode.next = curNode;
                evenNumberCurNode = evenNumberCurNode.next;
            }else {
                //奇数
                preNode = curNode;
            }
            curNode = curNode.next;
            index++;
        }
        //偶数存储节点最后值设置为null
        evenNumberCurNode.next = null;
        //拼接偶数存储节点
        preNode.next = evenNumberNode.next;
        return sentinel.next;
    }

}
