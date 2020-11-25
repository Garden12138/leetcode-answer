package 字母异位词分组;

import java.util.*;

/**
 * 给定一个字符串数组，将字母异位词组合在一起。字母异位词指字母相同，但排列不同的字符串。
 *
 * 示例：
 * 输入: ["eat", "tea", "tan", "ate", "nat", "bat"]
 * 输出:
 * [
 *   ["ate","eat","tea"],
 *   ["nat","tan"],
 *   ["bat"]
 * ]
 *
 * 说明：
 * 所有输入均为小写字母。
 * 不考虑答案输出的顺序。
 *
 * Created by Garden on 2020-11-25 13:35
 */
public class Solution72 {

    public List<List<String>> groupAnagrams(String[] strs) {
        //判空
        if (0 == strs.length) {
            return new ArrayList<>();
        }
        //使用哈希映射辅助实现
        Map<String,List<String>> map = new HashMap<>();
        //遍历字符串字符
        for (String s: strs) {
            //重新排序字符串字符
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String key = String.valueOf(chars);
            //若不存在，则初始化
            if (!map.containsKey(key)) {
                map.put(key,new ArrayList<>());
            }
            map.get(key).add(s);

        }
        //返回
        return new ArrayList<>(map.values());
    }

}
