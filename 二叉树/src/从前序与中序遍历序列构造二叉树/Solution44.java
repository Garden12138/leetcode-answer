package 从前序与中序遍历序列构造二叉树;

import java.util.HashMap;
import java.util.Map;

/**
 * Created by Garden on 2020-10-03 11:12
 */
public class Solution44 {

    //前序遍历数组当前节点下标，从第一个节点开始，每个节点为根节点
    private int preCurrIndex;

    //全局前序遍历数组
    private int[] preorder;
    //全局中序遍历数组
    private int[] inorder;

    //中序遍历数组元素值与元素下标对应关系
    private Map<Integer,Integer> inorderValueToKey;

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        //初始化
        this.preorder = preorder;
        this.inorder = inorder;
        this.preCurrIndex = 0;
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
        int preCurrVal = this.preorder[this.preCurrIndex];
        TreeNode treeNode = new TreeNode(preCurrVal);
        this.preCurrIndex++;

        //递归
        int inCurrIndex = this.inorderValueToKey.get(preCurrVal);
        //递归左子树
        TreeNode leftTree = this.dfs(inLeftIndex, inCurrIndex - 1);
        treeNode.left = leftTree;
        //递归右子树
        TreeNode rightTree = this.dfs(inCurrIndex + 1, inRightIndex);
        treeNode.right = rightTree;

        return treeNode;
    }

}
