package 移除链表元素;

/**
 * 删除链表中等于给定值 val 的所有节点。
 *
 * 示例：
 * 输入: 1->2->6->3->4->5->6, val = 6
 * 输出: 1->2->3->4->5
 *
 * Created by Garden on 2020-10-25 14:42
 */
public class Solution54 {

    public ListNode removeElements(ListNode head, int val) {
        //判空
        if (null == head) {
            return null;
        }

        //使用哨卫模式循环遍历链表，删除值为val的节点
        ListNode sentinel = new ListNode(0);
        sentinel.next = head;
        ListNode preNode = sentinel,curNode = head;
        while (null != curNode) {
            if (curNode.val == val) {
                preNode.next = curNode.next;
            }else {
                preNode = curNode;
            }
            curNode = curNode.next;
        }
        return sentinel.next;

    }

}
