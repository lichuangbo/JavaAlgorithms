package top.xiaotian.algorithms.tree;

import top.xiaotian.util.TreeNode;

/**
 * 114. 二叉树展开为链表
 * 给你二叉树的根结点 root ，请你将它展开为一个单链表：
 *
 * 展开后的单链表应该同样使用 TreeNode ，其中 right 子指针指向链表中下一个结点，而左子指针始终为 null 。
 * 展开后的单链表应该与二叉树 先序遍历 顺序相同。
 *
 *
 * 示例 1：
 *          1
 *        /  \
 *       2    5
 *     /  \    \
 *    3    4    6
 *
 * 输入：root = [1,2,5,3,4,null,6]
 * 输出：[1,null,2,null,3,null,4,null,5,null,6]
 * 示例 2：
 *
 * 输入：root = []
 * 输出：[]
 * 示例 3：
 *
 * 输入：root = [0]
 * 输出：[0]
 *
 *
 * 提示：
 *
 * 树中结点数在范围 [0, 2000] 内
 * -100 <= Node.val <= 100
 *
 *
 * 进阶：你可以使用原地算法（O(1) 额外空间）展开这棵树吗？
 */
public class Flatten {
    /**
     * 时间 O(n)
     * 空间 O(h) h 为树高，递归栈空间
     */
    public void flatten(TreeNode root) {
        if (root == null) {
            return;
        }

        flatten(root.left);
        flatten(root.right);
        TreeNode rightNode = root.right;

        root.right = root.left;
        root.left = null;

        TreeNode curr = root;
        while (curr.right != null) {
            curr = curr.right;
        }
        curr.right = rightNode;
    }

    /**
     * 时间 O(n)
     * 空间 O(1)
     *       1
     *     /  \
     *    2    5
     *  /  \    \
     * 3    4    6
     * curr指向1 pre指向4
     *       1
     *     /
     *    2
     *  /  \
     * 3    4
     *       \
     *        5
     *         \
     *         6
     * 将右子树拼接到左子树最右节点右边
     *      1
     *       \
     *        2
     *      /  \
     *     3    4
     *           \
     *            5
     *             \
     *             6
     * 移动左子树到右侧
     * curr=2,pre=3
     *      1
     *       \
     *        2
     *      /
     *     3
     *      \
     *       4
     *        \
     *         5
     *          \
     *           6
     * 1
     *  \
     *   2
     *    \
     *     3
     *      \
     *       4
     *        \
     *         5
     *          \
     *           6
     */
    public void flatten2(TreeNode root) {
        TreeNode curr = root;
        while (curr != null) {
            if (curr.left != null) {
                // 找到左子树的最右节点
                TreeNode pre = curr.left;
                while (pre.right != null) {
                    pre = pre.right;
                }
                // 将原右子树接到最右节点的右边
                pre.right = curr.right;
                // 将左子树移到右边
                curr.right = curr.left;
                curr.left = null;
            }
            curr = curr.right;
        }
    }
}
