package 寻找重复的子树;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 给定一棵二叉树，返回所有重复的子树。对于同一类的重复子树，你只需要返回其中任意一棵的根结点即可。
 * 两棵树重复是指它们具有相同的结构以及相同的结点值。
 *
 * 示例1：
 *         1
 *        / \
 *       2   3
 *      /   / \
 *     4   2   4
 *        /
 *       4
 *
 * 下面是两个重复的子树：
 *
 *       2
 *      /
 *     4
 *
 * 和
 *
 *     4
 *
 * Created by Garden on 2020-11-27 10:33
 */
public class Solution74 {

    //使用哈希映射辅助实现，key为子树序列化结果，value为相同序列化结果数量
    private Map<String,Integer> map;
    //声明返回数组
    List<TreeNode> nodeList;

    public List<TreeNode> findDuplicateSubtrees(TreeNode root) {
        //实例化map，nodeList
        map = new HashMap<>();
        nodeList = new ArrayList<>();
        //深度优先遍历，序列化子树
        serial(root);
        return nodeList;
    }

    //递归二叉树，返回子树序列化结果
    public String serial(TreeNode node) {
        //中断条件
        if (null == node) {
            return "#";
        }
        //序列化
        String serial = node.val + "-" + serial(node.left) + "-" + serial(node.right);
        //计算相同序列化结果数量
        map.put(serial,map.getOrDefault(serial,0) + 1);
        //判断是否两个相同重复子树，是则添加至返回数组，否则不做处理
        if (map.get(serial).intValue() == 2) {
            nodeList.add(node);
        }
        //返回序列化结果
        return serial;
    }

}
