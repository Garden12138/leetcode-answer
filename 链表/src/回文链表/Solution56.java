package 回文链表;

/**
 * 请判断一个链表是否为回文链表。
 *
 * 示例1：
 * 输入: 1->2
 * 输出: false
 *
 * 示例2：
 * 输入: 1->2->2->1
 * 输出: true
 *
 * Created by Garden on 2020/10/27.
 */
public class Solution56 {

    public boolean isPalindrome(ListNode head) {
        //判空
        if (null == head) {
            return true;
        }
        //获取链表前半部以及后半部（反转后）
        ListNode frontHalf = getFrontHalf(head);
        ListNode backHalf = reverseList(frontHalf.next);
        //判断是否为回文
        boolean isPalindrome = true;
        ListNode fh = head, bh = backHalf;
        while (isPalindrome && null != bh) {
            if (fh.val != bh.val) {
                isPalindrome = false;
            }
            fh = fh.next;
            bh = bh.next;
        }
        //恢复链表结构
        frontHalf.next = reverseList(backHalf);
        //返回结果
        return isPalindrome;
    }

    /**
     * 获取链表前半部
     * @param head
     * @return
     */
    public ListNode getFrontHalf(ListNode head){
        //使用快慢指针循环遍历
        //若链表节点数为奇数，快指针到达最后一个节点结束遍历，即 fast.next == null
        //若链表节点数为偶数，快指针到达倒数第二个节点结束遍历，即 fast.next.next == null
        ListNode slow = head, fast = head;
        while (null != fast.next && null != fast.next.next){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    /**
     * 反转链表
     * @param head
     * @return
     */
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
