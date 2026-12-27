package top.xiaotian.algorithms.array;

/**
 * 48. 旋转图像
 * 面试题 01.07. 旋转矩阵
 * 给你一幅由 N × N 矩阵表示的图像，其中每个像素的大小为 4 字节。请你设计一种算法，将图像旋转 90 度。
 * <p>
 * 不占用额外内存空间能否做到？
 * <p>
 * <p>
 * <p>
 * 示例 1:
 * <p>
 * 给定 matrix =
 * [
 * [1,2,3],
 * [4,5,6],
 * [7,8,9]
 * ],
 * <p>
 * 原地旋转输入矩阵，使其变为:
 * [
 * [7,4,1],
 * [8,5,2],
 * [9,6,3]
 * ]
 */
public class RotateImage {

    /**
     * 时间 O(n^2)
     * 空间 O(1)
     * 方式一
     *    /反对角线对称   -横轴对称
     * 1,2,3     9,6,3    7,4,1
     * 4,5,6     8,5,2    8,5,2
     * 7,8,9     7,4,1    9,6,3
     * 方式二
     *    \对角线对称   |竖轴对称
     * 1,2,3     1,4,7    7,4,1
     * 4,5,6     2,5,8    8,5,2
     * 7,8,9     3,6,9    9,6,3
     */
    public void rotate1(int[][] matrix) {
        // 反对角线对称
        int len = matrix.length;
        for (int i = 0; i < len; i++) {
            for (int j = 0; j < len - 1 - i; j++) {
                int tmp = matrix[i][j];
                matrix[i][j] = matrix[len - 1 - j][len - 1 - i];
                matrix[len - 1 - j][len - 1 - i] = tmp;
            }
        }
        // 横轴对称
        for (int j = 0; j < len; j++) {
            int m = 0, n = len - 1;
            while (m < n) {
                int tmp = matrix[m][j];
                matrix[m][j] = matrix[n][j];
                matrix[n][j] = tmp;

                m++; n--;
            }
        }
    }

    /**
     * 时间 O(n2) 主对角线上方三角区域，约 n(n-1)/2 次交换    共 n × n/2 次交换
     * 空间 O(1)
     */
    public void rotate2(int[][] matrix) {
        // 对角线对称
        int n = matrix.length;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int tmp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = tmp;
            }
        }
        // 竖轴对称
        for (int i = 0; i < n; i++) {
            int l = 0, r = n - 1;
            while (l < r) {
                int tmp = matrix[i][l];
                matrix[i][l] = matrix[i][r];
                matrix[i][r] = tmp;

                l++; r--;
            }
        }
    }
}
