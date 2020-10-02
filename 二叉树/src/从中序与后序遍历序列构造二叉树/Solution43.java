package 从中序与后序遍历序列构造二叉树;

import java.util.HashMap;
import java.util.Map;

/**
 * 根据一棵树的中序遍历与后序遍历构造二叉树。
 * 注意:
 * 你可以假设树中没有重复的元素。
 *
 * 例如，给出
 * 中序遍历 inorder = [9,3,15,20,7]
 * 后序遍历 postorder = [9,15,7,20,3]
 *
 * 返回如下的二叉树：
 *     3
 *    / \
 *   9  20
 *     /  \
 *    15   7
 *
 * Created by Garden on 2020-10-02 15:36
 */
public class Solution43 {


    //后序遍历数组当前节点下标，从最后一个节点开始，每个节点为根节点
    private int postCurrIndex;

    //全局后续遍历数组
    private int[] postorder;
    //全局中序遍历数组
    private int[] inorder;

    //中序遍历数组元素值与元素下标对应关系
    private Map<Integer,Integer> inorderValueToKey;


    public TreeNode buildTree(int[] inorder, int[] postorder) {

        //初始化
        this.postorder = postorder;
        this.inorder = inorder;
        this.postCurrIndex = this.postorder.length - 1;
        this.inorderValueToKey = new HashMap<>();
        for (int i = 0; i < this.inorder.length; i++) {
            this.inorderValueToKey.put(this.inorder[i],i);
        }

        //递归
        return dfs(0,this.inorder.length - 1);
    }

    public TreeNode dfs(int inLeftIndex, int inRightIndex) {

        //叶子节点结束递归
        if (inLeftIndex > inRightIndex) {
            return null;
        }

        //确定当前根节点
        int postCurrVal = this.postorder[this.postCurrIndex];
        TreeNode treeNode = new TreeNode(postCurrVal);
        this.postCurrIndex--;

        //递归
        int inCurrIndex = this.inorderValueToKey.get(postCurrVal);
        //递归右子树
        TreeNode rightTree = this.dfs(inCurrIndex + 1, inRightIndex);
        treeNode.right = rightTree;
        //递归左子树
        TreeNode leftTree = this.dfs(inLeftIndex, inCurrIndex - 1);
        treeNode.left = leftTree;

        return treeNode;
    }
}
