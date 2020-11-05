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

    public ListNode rotateRight(ListNode head, int k) {
        //判空
        if (null == head) {
            return null;
        }
        //使用快慢指针遍历
        //声明快慢指针
        ListNode fastNode = head;
        ListNode slowNode = head;
        //计算链表长度
        int len = 1;
        while (null != fastNode.next) {
            len++;
            fastNode = fastNode.next;
        }
        //构成环
        fastNode.next = head;
        //计算慢指针移动步数
        int slowNodeStep = len - k % len;
        //慢指针走移动步数少一步到达新头指针的前一位，断开环
        slowNodeStep -= 1;
        while (slowNodeStep > 0) {
            slowNode = slowNode.next;
            slowNodeStep--;
        }
        ListNode newHeadNode = slowNode.next;
        slowNode.next = null;
        return newHeadNode;
    }

}
