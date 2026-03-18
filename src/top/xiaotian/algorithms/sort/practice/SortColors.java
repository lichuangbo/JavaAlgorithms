package top.xiaotian.algorithms.sort.practice;

/**
 * 75. 颜色分类
 * 给定一个包含红色、白色和蓝色、共 n 个元素的数组 nums ，原地 对它们进行排序，使得相同颜色的元素相邻，并按照红色、白色、蓝色顺序排列。
 *
 * 我们使用整数 0、 1 和 2 分别表示红色、白色和蓝色。
 *
 * 必须在不使用库内置的 sort 函数的情况下解决这个问题。
 *
 *
 *
 * 示例 1：
 *
 * 输入：nums = [2,0,2,1,1,0]
 * 输出：[0,0,1,1,2,2]
 * 示例 2：
 *
 * 输入：nums = [2,0,1]
 * 输出：[0,1,2]
 *
 *
 * 提示：
 *
 * n == nums.length
 * 1 <= n <= 300
 * nums[i] 为 0、1 或 2
 *
 *
 * 进阶：
 *
 * 你能想出一个仅使用常数空间的一趟扫描算法吗？
 * @author lichuangbo
 * @version 1.0
 * @created 2021/1/2    88 215
 */
public class SortColors {
    /**
     * 计数排序思想
     * 时间 O(n)
     * 空间 O(k)
     */
    public void sortColors(int[] nums) {
        int[] count = new int[3];
        for (int num : nums) {
            count[num]++;
        }

        int k = 0;
        for (int i = 0; i < count[0]; i++) {
            nums[k++] = 0;
        }
        for (int i = 0; i < count[1]; i++) {
            nums[k++] = 1;
        }
        for (int i = 0; i < count[2]; i++) {
            nums[k++] = 2;
        }
    }
}
