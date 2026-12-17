# Tic Tac Toe

## Problem

在 n × n 棋盘上实现 move(row, col, player)。保证落子合法，不会重复占用格子。若本次落子使一行、一列或整条对角线被同一玩家占满，返回玩家编号，否则返回 0。

## 推荐算法

**给双方记相反的分数，只更新经过落子的线**

用 +1 表示玩家 1，−1 表示玩家 2。长度为 n 的一条线只有全部属于同一个玩家时，分数的绝对值才能达到 n。新的一步只能改变所在行、列以及可能经过的两条对角线。

初始化时间 O(n)，每次落子时间 O(1)，额外空间 O(n)。

## 伪代码

```text
为每行、每列和两条对角线准备初始为 0 的累计分
玩家 1 落子记 +1，玩家 2 落子记 −1
更新所在行和所在列
行号等于列号时更新主对角线；行列号之和为 n − 1 时更新副对角线
若有一条线的累计分绝对值达到 n，返回当前玩家
否则返回 0，继续游戏
```

## Solution

```java
class TicTacToe {
    private final int[] rows, cols;
    private int diagonal, antiDiagonal;

    public TicTacToe(int n) {
        rows = new int[n];
        cols = new int[n];
    }

    public int move(int row, int col, int player) {
        int n = rows.length;
        int delta = player == 1 ? 1 : -1;
        rows[row] += delta;
        cols[col] += delta;
        if (row == col) diagonal += delta;
        if (row + col == n - 1) antiDiagonal += delta;
        if (Math.abs(rows[row]) == n || Math.abs(cols[col]) == n ||
                Math.abs(diagonal) == n || Math.abs(antiDiagonal) == n) {
            return player;
        }
        return 0;
    }
}
```

## 原有实现

[查看原始 Java 文件](./solution.java)
