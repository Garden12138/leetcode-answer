package 面试题0206回文链表;

import java.util.Stack;

/**
 * 编写一个函数，检查输入的链表是否是回文的。
 *
 * 示例1：
 * 输入： 1->2
 * 输出： false
 *
 * 示例2：
 * 输入： 1->2->2->1
 * 输出： true
 *
 * 进阶：
 * 你能否用 O(n) 时间复杂度和 O(1) 空间复杂度解决此题？
 *
 * @author Garden
 * @date: 2023/3/8 20:57
 */
public class Solution99 {


    public boolean isPalindrome(ListNode head) {
        Stack<Integer> inStack = new Stack<>();
        ListNode h = head;
        while (h != null) {
            inStack.push(h.val);
            h = h.next;
        }
        while (!inStack.isEmpty()) {
            if (inStack.pop() != head.val) {
                return false;
            }
            head = head.next;
        }
        return true;
    }



}
