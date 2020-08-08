package 最长公共前缀;

/**
 * 编写一个函数来查找字符串数组中的最长公共前缀
 * 如果不存在公共前缀，返回空字符串""
 * 示例1：
 * 输入: ["flower","flow","flight"]
 * 输出: "fl"
 * 示例2：
 * 输入: ["dog","racecar","car"]
 * 输出: ""
 * 解释: 输入不存在公共前缀。
 * Created by Garden on 2020-08-08 14:40
 */
public class Solution7 {

    public String longestCommonPrefix(String[] strs) {
        //判空
        if (0 == strs.length) {
            return "";
        }
        //循环字符串数组，寻找最短字符串，取其长度作为匹配每个字符串字符的边界
        int minLength = strs[0].length();
        for (int i = 1; i < strs.length; i++) {
            if (strs[i].length() < minLength) {
                minLength = strs[i].length();
            }
        }
        //匹配每个字符串前缀字符
        StringBuffer longestCommonPrefixBuff = new StringBuffer();
        for(int j = 0; j < minLength; j++) {
            for (int i = 0; i < strs.length - 1; i++) {
                if (strs[i].charAt(j) != strs[i + 1].charAt(j)) {
                    //匹配失败，返回结果
                    return longestCommonPrefixBuff.toString();
                }
            }
            //匹配成功，记录字符
            longestCommonPrefixBuff.append(strs[0].charAt(j));
        }
        return longestCommonPrefixBuff.toString();
    }

}
