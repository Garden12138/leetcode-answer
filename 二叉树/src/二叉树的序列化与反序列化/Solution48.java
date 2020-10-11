package 二叉树的序列化与反序列化;

import java.util.*;

/**
 * 序列化是将一个数据结构或者对象转换为连续的比特位的操作，进而可以将转换后的数据存储在一个文件或者内存中，同时也可以通过网络传输到另一个计算机环境，采取相反方式重构得到原数据。
 * 请设计一个算法来实现二叉树的序列化与反序列化。这里不限定你的序列 / 反序列化算法执行逻辑，你只需要保证一个二叉树可以被序列化为一个字符串并且将这个字符串反序列化为原始的树结构
 *
 * 示例：
 * 你可以将以下二叉树：
 *
 *     1
 *    / \
 *   2   3
 *      / \
 *     4   5
 * 序列化为 "[1,2,3,null,null,4,5]"
 *
 * 提示: 这与 LeetCode 目前使用的方式一致，详情请参阅 LeetCode 序列化二叉树的格式。你并非必须采取这种方式，你也可以采用其他的方法解决这个问题。
 * 说明: 不要使用类的成员 / 全局 / 静态变量来存储状态，你的序列化和反序列化算法应该是无状态的。
 *
 * Created by Garden on 2020-10-11 14:46
 */
public class Solution48 {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        //层序遍历，存储节点

        //声明序列化数组，用于存储序列化后元素
        List<Integer> serializeList = new ArrayList<>();

        //判空
        if (null == root) {
            return serializeList.toString();
        }

        //遍历
        Queue<TreeNode> queue =  new LinkedList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            for (int i = 0; i < levelSize; i++) {
                TreeNode currNode = queue.poll();
                if (null != currNode) {
                    serializeList.add(currNode.val);
                    queue.offer(currNode.left);
                    queue.offer(currNode.right);
                }else {
                    serializeList.add(null);
                }
            }
        }

        return serializeList.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        //根据层序遍历结果，构建二叉树

        //判空
        if (null ==  data) {
            return null;
        }

        //层序遍历结果转值数组
        data = data.replace("[","").replace("]","");
        String[] vals = data.split(",");

        //遍历
        Queue<TreeNode> queue = new LinkedList<>();
        TreeNode root = new TreeNode(Integer.parseInt(vals[0]));
        queue.offer(root);

        for (int i = 1; i < vals.length; i++) {
            TreeNode parentNode = queue.poll();
            if (null != vals[i]) {
                TreeNode left = new TreeNode(Integer.parseInt(vals[i]));
                parentNode.left = left;
                queue.offer(left);
            }
            if (null != vals[++i]) {
                TreeNode right = new TreeNode(Integer.parseInt(vals[i]));
                parentNode.right = right;
                queue.offer(right);
            }
        }

        return root;
    }

}
