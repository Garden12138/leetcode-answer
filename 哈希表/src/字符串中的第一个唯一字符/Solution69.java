package 字符串中的第一个唯一字符;

import java.util.HashMap;
import java.util.Map;

/**
 * 给定一个字符串，找到它的第一个不重复的字符，并返回它的索引。如果不存在，则返回 -1。
 *
 * 示例：
 * s = "leetcode"
 * 返回 0
 *
 * s = "loveleetcode"
 * 返回 2
 *
 * 提示：你可以假定该字符串只包含小写字母。
 * Created by Garden on 2020-11-22 14:30
 */
public class Solution69 {

    public int firstUniqChar(String s) {
        //声明第一个不重复的字符索引
        int index = -1;
        //使用哈希映射辅助实现
        Map<Character,Integer> map = new HashMap<>();
        //遍历字符串字符，维护字符串每个字符及其出现的次数
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (map.containsKey(ch)) {
                map.put(ch,map.get(ch) + 1);
            }else {
                map.put(ch,1);
            }
        }
        //遍历字符串字符，查找第一个不重复的字符
        for (int i = 0; i < s.length(); i++) {
            if (map.get(s.charAt(i)).intValue() == 1) {
                index = i;
                break;
            }
        }
        return index;
    }

}
