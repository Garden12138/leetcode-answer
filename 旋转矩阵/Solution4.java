/**
 * 给你一幅由 N × N 矩阵表示的图像，其中每个像素的大小为 4 字节。请你设计一种算法，将图像旋转 90 度。
 * 不占用额外内存空间能否做到？
 *
 * 给定 matrix =
 * [
 *   [ 5, 1, 9,11],
 *   [ 2, 4, 8,10],
 *   [13, 3, 6, 7],
 *   [15,14,12,16]
 * ],
 *
 * 原地旋转输入矩阵，使其变为:
 * [
 *   [15,13, 2, 5],
 *   [14, 3, 4, 1],
 *   [12, 6, 8, 9],
 *   [16, 7,10,11]
 * ]
 *
 */
class Solution4 {
    public void rotate(int[][] matrix) {
        //计算旋转循环对角线上起始坐标的范围，在坐标范围内进行旋转循环
        int coordinate = ((matrix.length) / 2) - 1;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                //旋转循环
                //使用大写I,J作为循环标记
                int I = i;
                int J = j;
                //设置单次旋转循环结束标志
                int endi = I;
                int endj = J;
                //初始化上一次临时变量，当前变量
                int lastTmp = matrix[I][J];
                int curTmp = matrix[I][J];
                do {
                    //对目标元素取值，放置当前临时变量
                    curTmp = matrix[I][J];
                    //赋值上一次取值
                    matrix[I][J] = lastTmp;
                    //更新上一次取值
                    lastTmp = curTmp;
                    //更新旋转坐标[I,J] => [I,len - J]
                    I = J;
                    J = matrix.length - I;
                } while (I != endi && J != endj);
            }
        }

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.err.print(matrix[i][j] + " ");
            }
            System.err.println();
        }
    }

    public static void main(String[] args) {
        Solution4 solution4 = new Solution4();
        solution4.rotate(new int[][]{{1,2,3},{4,5,6},{7,8,9}});
    }
}