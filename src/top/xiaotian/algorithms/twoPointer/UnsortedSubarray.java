package top.xiaotian.algorithms.twoPointer;

import java.util.Arrays;

/**
 * 581. 最短无序连续子数组
 * 给你一个整数数组 nums ，你需要找出一个 连续子数组 ，如果对这个子数组进行升序排序，那么整个数组都会变为升序排序。
 *
 * 请你找出符合题意的 最短 子数组，并输出它的长度。
 *
 *
 *
 * 示例 1：
 *
 * 输入：nums = [2,6,4,8,10,9,15]
 * 输出：5
 * 解释：你只需要对 [6, 4, 8, 10, 9] 进行升序排序，那么整个表都会变为升序排序。
 * 示例 2：
 *
 * 输入：nums = [1,2,3,4]
 * 输出：0
 * 示例 3：
 *
 * 输入：nums = [1]
 * 输出：0
 *
 *
 * 提示：
 *
 * 1 <= nums.length <= 104
 * -105 <= nums[i] <= 105
 *
 *
 * 进阶：你可以设计一个时间复杂度为 O(n) 的解决方案吗？
 */
public class UnsortedSubarray {

    /**
     * 排序后对比两个数组
     * 原数组
     * 2,6,4,8,10,9,15
     * 排序后数组
     * 2,4,6,8,9,10,15
     *   i        j
     * 时间 O(nlogn)
     * 空间 O(n)
     */
    public int findUnsortedSubarray(int[] nums) {
        int length = nums.length;
        int[] sort = new int[length];
        System.arraycopy(nums, 0, sort, 0, length);
        Arrays.sort(sort);

        int i = 0, j = length - 1;
        while (i <= j && nums[i] == sort[i]) {
            i++;
        }
        while (i <= j && nums[j] == sort[j]) {
            j--;
        }
        return j - i + 1;
    }

    /**
     * 时间 O(n)
     * 空间 O(1)
     */
    public int findUnsortedSubarray2(int[] nums) {
        int n = nums.length;
        int max = Integer.MIN_VALUE;  // 记录从左到右的最大值
        int right = -1;                // 右边界，初始为-1表示未找到
        // 第一次扫描：确定右边界，定位从左到右最后一个乱序的位置
        for (int i = 0; i < n; i++) {
            if (nums[i] < max) {
                right = i;            // 当前元素小于最大值，需要排序，更新右边界（它本应出现在 max 的左边（因为它比前面的某个最大值小），所以它需要被重新排序）
            } else {
                max = nums[i];         // 更新最大值
            }
        }

        int min = Integer.MAX_VALUE;   // 记录从右到左的最小值
        int left = n;                   // 左边界，初始为n表示未找到
        // 第二次扫描：确定左边界，定位从右到左最后一个乱序的位置
        for (int i = n - 1; i >= 0; i--) {
            if (nums[i] > min) {
                left = i;              // 当前元素大于最小值，需要排序，更新左边界
            } else {
                min = nums[i];          // 更新最小值
            }
        }

        // 如果right仍为-1，说明数组已经有序
        return right == -1 ? 0 : right - left + 1;
    }
}
