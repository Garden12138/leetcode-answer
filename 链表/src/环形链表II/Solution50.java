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
        // 第一个节点为慢指针起始位置，第二个节点为快指针起始位置
        // 慢指针偏移量为1，快指针偏移量为2

        //判空
        if (null == head || null == head.next) {
            return null;
        }
        //初始化快慢指针起始位置
        ListNode slowPoint = head;
        ListNode fastPoint = head.next;

        //初始化存储快指针轨迹队列以及辅助判断是否已访问的哈希表
        Queue<ListNode> queue = new LinkedList<>();
        Set<ListNode> visitedSet = new HashSet<>();

        //循环遍历，若快慢指针不相等则指针偏移
        while (slowPoint != fastPoint) {
            //判断快指针是否抵达终点，若是则该链表不是环形链表
            if (null == fastPoint || null == fastPoint.next) {
                return null;
            }
            //存储快指针轨迹
            queue.offer(fastPoint);
            //指针偏移
            slowPoint = slowPoint.next;
            fastPoint = fastPoint.next.next;
        }
        //快指针遇上慢指针，该链表是环形链表
        while (!queue.isEmpty()) {
            ListNode node = queue.poll();
            if (visitedSet.contains(node)) {
                return node;
            }
            visitedSet.add(node);
        }
        return null;
    }

}
