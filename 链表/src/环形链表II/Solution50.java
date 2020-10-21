package 环形链表II;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

/**
 * 给定一个链表，返回链表开始入环的第一个节点。 如果链表无环，则返回 null。
 * 为了表示给定链表中的环，我们使用整数 pos 来表示链表尾连接到链表中的位置（索引从 0 开始）。 如果 pos 是 -1，则在该链表中没有环。注意，pos 仅仅是用于标识环的情况，并不会作为参数传递到函数中。
 * 说明：不允许修改给定的链表。
 *
 * Created by Garden on 2020/10/21.
 */
public class Solution50 {

    public ListNode detectCycle(ListNode head) {
        //使用快慢指针循环遍历
        // 第一个节点为快慢指针起始位置
        // 慢指针偏移量为1，快指针偏移量为2

        //判空
        if (null == head) {
            return null;
        }

        //初始化快慢指针起始位置
        ListNode slowPoint = head;
        ListNode fastPoint = head;


        //循环遍历
        while (true) {
            //判断快指针是否抵达终点，若是则该链表不是环形链表
            if (null == fastPoint || null == fastPoint.next) {
                return null;
            }
            //指针偏移
            slowPoint = slowPoint.next;
            fastPoint = fastPoint.next.next;
            //判断快指针是否追上慢指针，若是则该链表是环形链表
            if (slowPoint == fastPoint) {
                break;
            }
        }

        //链表为环形链表，假设进环前的路径长度为a，环路径长度为b。
        // 快指针与慢指针存在以下关系：快指针每次行走的路径长度为慢指针的两倍：f = 2s；快指针与慢指针相遇时，快指针比慢指针多走路径长度：f = s + nb。（n为环数整数倍）
        // 由以上关系可得：快指针与慢指针相遇时，s = nb，f = 2nb；走完整个环形链表可表示为a + nb。
        // 综上所诉，当快指针与慢指针相遇时，慢指针已走了s = nb，此时只要再走a就可以到达环形入口，正好从开始位置走到环形入口也为a。
        // 故将快指针重置起始节点与慢指针以相同的偏移量1移动，若相遇则此时此节点为环形入口节点。
        fastPoint = head;
        while (fastPoint != slowPoint) {
            slowPoint = slowPoint.next;
            fastPoint = fastPoint.next;
        }
        return fastPoint;
    }

}
