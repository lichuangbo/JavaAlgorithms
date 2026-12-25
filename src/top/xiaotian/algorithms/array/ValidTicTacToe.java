package top.xiaotian.algorithms.array;

/**
 * 794. 有效的井字游戏
 * 给你一个字符串数组 board 表示井字游戏的棋盘。当且仅当在井字游戏过程中，棋盘有可能达到 board 所显示的状态时，才返回 true 。
 *
 * 井字游戏的棋盘是一个 3 x 3 数组，由字符 ' '，'X' 和 'O' 组成。字符 ' ' 代表一个空位。
 *
 * 以下是井字游戏的规则：
 *
 * 玩家轮流将字符放入空位（' '）中。
 * 玩家 1 总是放字符 'X' ，而玩家 2 总是放字符 'O' 。
 * 'X' 和 'O' 只允许放置在空位中，不允许对已放有字符的位置进行填充。
 * 当有 3 个相同（且非空）的字符填充任何行、列或对角线时，游戏结束。
 * 当所有位置非空时，也算为游戏结束。
 * 如果游戏结束，玩家不允许再放置字符。
 *
 *
 * 示例 1：
 * 输入：board = ["O  ","   ","   "]
 * 输出：false
 * 解释：玩家 1 总是放字符 "X" 。
 *
 * 示例 2：
 * 输入：board = ["XOX"," X ","   "]
 * 输出：false
 * 解释：玩家应该轮流放字符。
 *
 * 示例 3:
 * 输入：board = ["XOX","O O","XOX"]
 * 输出：true
 *
 *
 * 提示：
 *
 * board.length == 3
 * board[i].length == 3
 * board[i][j] 为 'X'、'O' 或 ' '
 */
public class ValidTicTacToe {
    /**
     * 时间 O(1)，常量级，len=3
     * 空间 O(1)
     */
    public boolean validTicTacToe(String[] board) {
        int len = board.length;
        char[][] chars = new char[len][len];
        for (int i = 0; i < len; i++) {
            chars[i] = board[i].toCharArray();
        }

        // 统计数目
        int xNum = 0, oNum = 0;
        for (int i = 0; i < len; i++) {
            for (int j = 0; j < len; j++) {
                if (chars[i][j] == 'X') {
                    xNum++;
                } else if (chars[i][j] == 'O') {
                    oNum++;
                }
            }
        }

        // 校验数量：X执先手，X的数量>=O的数量
        if (xNum < oNum) return false;
        // 校验数量：交替落子，X的数量最多比O的数量多1，否则不合规
        if (xNum > oNum + 1) return false;

        boolean xWin = checkWin(chars, 'X'), oWin = checkWin(chars, 'O');
        // 不可能都赢
        if (xWin && oWin) return false;
        // X执先手，如果X赢，必定X落得最后一子  => xNum=oNum+1
        if (xWin && xNum != oNum + 1) return false;
        // 如果O赢，必定O落得最后一字 => 数目相等
        if (oWin && xNum != oNum) return false;

        return true;
    }

    private boolean checkWin(char[][] chars, char ch) {
        for (int i = 0; i < chars.length; i++) {
            // 行连线
            if (chars[0][i] == ch && chars[1][i] == ch && chars[2][i] == ch) return true;
            // 列连线
            if (chars[i][0] == ch && chars[i][1] == ch && chars[i][2] == ch) return true;
        }
        // 对角连线
        if (chars[0][0] == ch && chars[1][1] == ch && chars[2][2] == ch) return true;
        if (chars[0][2] == ch && chars[1][1] == ch && chars[2][0] == ch) return true;
        return false;
    }
}

