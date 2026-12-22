package top.xiaotian.algorithms.binarySearch.rotated_sorted_array;

/**
 * 33. 搜索旋转排序数组
 * 整数数组 nums 按升序排列，数组中的值 互不相同 。
 *
 * 在传递给函数之前，nums 在预先未知的某个下标 k（0 <= k < nums.length）上进行了 向左旋转，使数组变为 [nums[k], nums[k+1], ..., nums[n-1],
 * nums[0], nums[1], ..., nums[k-1]]（下标 从 0 开始 计数）。例如， [0,1,2,4,5,6,7] 下标 3 上向左旋转后可能变为 [4,5,6,7,0,1,2] 。
 *
 * 给你 旋转后 的数组 nums 和一个整数 target ，如果 nums 中存在这个目标值 target ，则返回它的下标，否则返回 -1 。
 *
 * 你必须设计一个时间复杂度为 O(log n) 的算法解决此问题。
 *
 *
 *
 * 示例 1：
 *
 * 输入：nums = [4,5,6,7,0,1,2], target = 0
 * 输出：4
 * 示例 2：
 *
 * 输入：nums = [4,5,6,7,0,1,2], target = 3
 * 输出：-1
 * 示例 3：
 *
 * 输入：nums = [1], target = 0
 * 输出：-1
 *
 *
 * 提示：
 *
 * 1 <= nums.length <= 5000
 * -104 <= nums[i] <= 104
 * nums 中的每个值都 独一无二
 * 题目数据保证 nums 在预先未知的某个下标上进行了旋转
 * -104 <= target <= 104
 */
public class RotatedSortedArray {
    public int search(int[] nums, int target) {
        /**
         * 每一轮 mid 把当前区间分成左右两半，至少有一半是递增有序的。先看哪一半有序，再看 target 是否落在那一半的值范围内；在就进那一半，不在就去另一半
         * 4 5 6 7 0 1 2    target=0
         * l=0, r=6, m=3    nums[3]=7
         * [4 5 6 7]有序，看target=0在不在这个区间内
         * target=0不在区间内，看另一半，执行l=m+1=4
         * l=4, r=6, m=5    nums[5]=1
         * [0 1]有序，看target=0在不在这个区间内
         * target=0在区间内，收缩边界，执行r=m-1=4
         * l=4, r=4, m=4    nums[4]=0
         * nums[4]=target,退出循环
         */
        if (nums == null || nums.length == 0) {
            return -1;
        }
        int l = 0, r = nums.length - 1;
        while (l <= r) {
            int m = l + (r - l) / 2;
            if (nums[m] == target) {
                return m;
            }

            if (nums[l] <= nums[m]) {// [l,m]是有序上升段
                // target元素在[l...m)上升区间中，更新r区间
                // 为什么不写target <= nums[m]？因为上方已经判断了nums[m] == target的情况
                if (nums[l] <= target && target < nums[m]) {
                    r = m - 1;
                } else {
                    l = m + 1;
                }
            } else {// [m,r]是有序上升段
                // target元素在(m...r]上升区间中，更新l区间
                if (nums[m] < target && target <= nums[r]) {
                    l = m + 1;
                } else {
                    r = m - 1;
                }
            }
        }
        return -1;
    }
}
