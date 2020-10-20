package 环形链表;

/**
 * 给定一个链表，判断链表中是否有环。
 * 如果链表中有某个节点，可以通过连续跟踪 next 指针再次到达，则链表中存在环。 为了表示给定链表中的环，我们使用整数 pos 来表示链表尾连接到链表中的位置（索引从 0 开始）。 如果 pos 是 -1，则在该链表中没有环。注意：pos 不作为参数进行传递，仅仅是为了标识链表的实际情况。
 * 如果链表中存在环，则返回 true 。 否则，返回 false 。
 *
 * Created by Garden on 2020/10/20.
 */
public class Solution49 {

    public boolean hasCycle(ListNode head) {
        //使用快慢指针循环遍历
        // 第一个节点为慢指针起始位置，第二个节点为快指针起始位置
        // 慢指针偏移量为1，快指针偏移量为2

        //判空
        if (null == head || null == head.next) {
            return false;
        }
        //初始化快慢指针起始位置
        ListNode slowPoint = head;
        ListNode fastPoint = head.next;

        //循环遍历，若快慢指针不相等则指针偏移
        while (slowPoint != fastPoint) {
            //判断快指针是否抵达终点，若是则该链表不是环形链表
            if (null == fastPoint || null == fastPoint.next) {
                return false;
            }
            slowPoint = slowPoint.next;
            fastPoint = fastPoint.next.next;
        }
        //快指针遇上慢指针，该链表是环形链表
        return true;
    }

}
