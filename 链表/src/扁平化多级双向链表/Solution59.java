package 扁平化多级双向链表;

/**
 * 多级双向链表中，除了指向下一个节点和前一个节点指针之外，它还有一个子链表指针，可能指向单独的双向链表。这些子列表也可能会有一个或多个自己的子项，依此类推，生成多级数据结构，如下面的示例所示。
 * 给你位于列表第一级的头节点，请你扁平化列表，使所有结点出现在单级双链表中。
 *
 * 示例1：
 * 输入：head = [1,2,3,4,5,6,null,null,null,7,8,9,10,null,null,11,12]
 * 输出：[1,2,3,7,8,11,12,9,10,4,5,6]
 *  1---2---3---4---5---6--NULL
            |
            7---8---9---10--NULL
                |
               11--12--NULL
 *
 * 示例2：
 * 输入：head = [1,2,null,3]
 * 输出：[1,3,2]
 *  1---2---NULL
    |
    3---NULL
 *
 * 示例3：
 * 输入：head = []
 * 输出：[]
 *
 * Created by Garden on 2020/11/2.
 */
public class Solution59 {

    public Node flatten(Node head) {
        //声明当前节点
        Node curNode = head;
        //使用迭代方式遍历
        while (null != curNode) {
            //若当前节点存在子节点，则找出子节点及其层级并拼接在当前节点后面
            if (null != curNode.child) {
                //暂存下一节点
                Node nextNode = curNode.next;
                //建立当前节点与子节点的关系（当前节点next指向子节点后，子节点不存在，应设置为null）
                Node childNode = curNode.child;
                curNode.next = childNode;
                curNode.child = null;
                childNode.prev = curNode;
                //遍历子节点，直至链尾，建立当前子节点与下一个节点的关系
                while (null != childNode.next) {
                    childNode = childNode.next;
                }
                childNode.next = nextNode;
                if (null != nextNode) {
                    nextNode.prev = childNode;
                }
            }
            //偏移当前节点
            curNode = curNode.next;
        }
        //返回节点
        return head;
    }

}
