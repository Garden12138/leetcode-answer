package 复制带随机指针的链表;

/**
 * Created by Garden on 2020-11-03 11:13
 */
public class Node {

    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }

}
