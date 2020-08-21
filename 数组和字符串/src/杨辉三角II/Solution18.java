package 杨辉三角II;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 给定一个非负索引 k，其中 k ≤ 33，返回杨辉三角的第 k 行。
 *
 * Created by Garden on 2020/8/21.
 */
public class Solution18 {

    public List<Integer> getRow(int rowIndex) {
        //使用二维数组进行存储，初始化二维数组
        Integer[][] arry = new Integer[rowIndex + 1][];
        //每行开始第一位以及最后一位赋值1，如果开始第一位以及最后一位之间存在其他元素，
        //即行数 - 2 > 0，则取该区间并在该区间循环遍历赋值（取该下标下的上一行 + 上一行的前一位）
        for (int i = 0; i < rowIndex + 1; i++) {
            Integer[] subArry = new Integer[i + 1];
            subArry[0] = 1;
            subArry[(i + 1) - 1] = 1;
            if ((i + 1) - 2 > 0) {
                for(int j = 1; j < (i + 1) - 1; j++) {
                    subArry[j] = arry[i - 1][j] + arry[i - 1][j - 1];
                }
            }
            arry[i] = subArry;
        }
        return Arrays.asList(arry[rowIndex]);
    }

    public static void main(String[] args) {
        Solution18 solution18 = new Solution18();
        List<Integer> list = solution18.getRow(3);
        list.forEach(e -> {
            System.err.print(e + " ");
        });
    }

}
