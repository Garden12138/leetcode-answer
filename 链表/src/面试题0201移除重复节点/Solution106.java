package 面试题0201移除重复节点;

import java.util.HashSet;
import java.util.Set;

/**
 * 编写代码，移除未排序链表中的重复节点。保留最开始出现的节点。
 *
 * 示例1：
 * 输入：[1, 2, 3, 3, 2, 1]
 * 输出：[1, 2, 3]
 * 示例2：
 * 输入：[1, 1, 1, 1, 2]
 * 输出：[1, 2]
 *
 * 提示：
 * 链表长度在[0, 20000]范围内。
 * 链表元素在[0, 20000]范围内。
 *
 * 提示：如果不得使用临时缓冲区，该怎么解决？
 *
 * @author Garden
 * @date: 2023/3/16 20:53
 */
public class Solution106 {

    public ListNode removeDuplicateNodes(ListNode head) {
        ListNode n1 = new ListNode(-1);
        n1.next = head;
        ListNode n2 = head;
        Set<Integer> set = new HashSet<>();
        while(n2 != null) {
            if(set.contains(n2.val)) {
                // 存在重复节点，删除
                n1.next = n2.next;
                n2 = n2.next;
            } else {
                // 不存在重复节点，记录节点值
                set.add(n2.val);
                n1 = n1.next;
                n2 = n2.next;
            }
        }
        return head;
    }

}
