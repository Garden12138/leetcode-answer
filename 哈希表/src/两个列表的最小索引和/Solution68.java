package 两个列表的最小索引和;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 假设Andy和Doris想在晚餐时选择一家餐厅，并且他们都有一个表示最喜爱餐厅的列表，每个餐厅的名字用字符串表示。
 * 你需要帮助他们用最少的索引和找出他们共同喜爱的餐厅。 如果答案不止一个，则输出所有答案并且不考虑顺序。 你可以假设总是存在一个答案。
 *
 * 示例1：
 * 输入:
 * ["Shogun", "Tapioca Express", "Burger King", "KFC"]
 * ["Piatti", "The Grill at Torrey Pines", "Hungry Hunter Steakhouse", "Shogun"]
 * 输出: ["Shogun"]
 * 解释: 他们唯一共同喜爱的餐厅是“Shogun”。
 *
 * 示例2：
 * 输入:
 * ["Shogun", "Tapioca Express", "Burger King", "KFC"]
 * ["KFC", "Shogun", "Burger King"]
 * 输出: ["Shogun"]
 * 解释: 他们共同喜爱且具有最小索引和的餐厅是“Shogun”，它有最小的索引和1(0+1)。
 *
 * Created by Garden on 2020-11-19 11:15
 */
public class Solution68 {

    public String[] findRestaurant(String[] list1, String[] list2) {
        //使用哈希映射辅助实现
        Map<String,Integer> map1 = new HashMap<>();
        Map<Integer,List<String>> map2 = new HashMap<>();
        //遍历list1,保存list1字符串及其索引
        for (int i = 0; i < list1.length; i++) {
            map1.put(list1[i],i);
        }
        //遍历list2,若字符串存在map1中，则计算索引和并存在map2
        for (int i = 0; i < list2.length; i++) {
            if (map1.containsKey(list2[i])) {
                System.err.println("name: " + list2[i]);
                int curIndexSum = map1.get(list2[i]) + i;
                System.err.println("curIndexSum: " + curIndexSum);
                List<String> list = map2.get(curIndexSum) == null ? new ArrayList<>() : map2.get(curIndexSum);
                list.add(list2[i]);
                map2.put(curIndexSum,list);
            }
        }
        //计算map2中最小索引和并返回
        int minIndexSum = 2000;
        for (Integer indexSum : map2.keySet()) {
            if (indexSum.intValue() < minIndexSum) {
                minIndexSum = indexSum;
            }
        }
        List<String> resList = map2.get(minIndexSum);
        return resList.toArray(new String[resList.size()]);
    }

    public static void main(String[] args) {
        String[] list1 = new String[]{"Shogun","Tapioca Express","Burger King","KFC"};
        String[] list2 = new String[]{"KFC","Burger King","Tapioca Express","Shogun"};
        Solution68 solution68 = new Solution68();
        String[] restaurant = solution68.findRestaurant(list1,list2);
        for (String one : restaurant) {
            System.err.println(one);
        }
    }

}
