package 复制带随机指针的链表;

import java.util.HashMap;
import java.util.Map;

/**
 * 给定一个链表，每个节点包含一个额外增加的随机指针，该指针可以指向链表中的任何节点或空节点。
 * 要求返回这个链表的 深拷贝。
 *
 * 示例1：
 * 输入：head = [[7,null],[13,0],[11,4],[10,2],[1,0]]
 * 输出：[[7,null],[13,0],[11,4],[10,2],[1,0]]
 *
 * 示例2：
 * 输入：head = [[1,1],[2,1]]
 * 输出：[[1,1],[2,1]]
 *
 * 示例3：
 * 输入：head = [[3,null],[3,0],[3,null]]
 * 输出：[[3,null],[3,0],[3,null]]
 *
 * 示例4：
 * 输入：head = []
 * 输出：[]
 * 解释：给定的链表为空（空指针），因此返回 null。
 *
 * Created by Garden on 2020-11-03 11:12
 */
public class Solution60 {

    public Node copyRandomList(Node head) {
        //判空
        if (null == head) {
            return null;
        }
        //声明当前节点
        Node curNode = head;
        //建立原链表以及复制链表的Hash对应关系
        Map<Node,Node> hash = new HashMap<>();
        while (null != curNode) {
            hash.put(curNode,new Node(curNode.val));
            curNode = curNode.next;
        }
        //赋值复制链表的节点
        curNode = head;
        while (null != curNode) {
            hash.get(curNode).next = hash.get(curNode.next);
            hash.get(curNode).random = hash.get(curNode.random);
            curNode = curNode.next;
        }
        return hash.get(head);
    }

}
