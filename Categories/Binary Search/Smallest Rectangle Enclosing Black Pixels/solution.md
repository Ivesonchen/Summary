# Smallest Rectangle Enclosing Black Pixels

| Field | Value |
| --- | --- |
| Category | Binary Search |

## Problem

An image is represented by a binary matrix with 0 as a white pixel and 1 as a black pixel. The black pixels are connected, i.e., there is only one black region. Pixels are connected horizontally and vertically. Given the location (x, y) of one of the black pixels, return the area of the smallest (axis-aligned) rectangle that encloses all black pixels.

For example, given the following image:

```text
[
  "0010",
  "0110",
  "0100"
]
```

and x = 0, y = 2,

Return 6.

## 推荐算法

**利用黑色区域连通的条件，分四次二分找边界**

从一个黑点沿上下左右走到另一个黑点，不可能跳过中间的整行或整列。因此有黑点的行连续，有黑点的列也连续。以已知黑点为界，向上、向左找首个有黑点的位置，向下、向右找黑色范围结束后的第一个位置。

m 行、n 列，每次判定扫描一行或一列，时间 O(n log(m + 1) + m log(n + 1))，额外空间 O(1)。

## 伪代码

```text
若图像为空，返回 0
检查一行或一列时，只要发现像素 1 就判为有黑点
在第 0 至 x 行找首个有黑点的行 top，在第 0 至 y 列找首个有黑点的列 left
从 x + 1 行、y + 1 列分别找首个全白行 bottom、全白列 right
	找不到全白行或列时，边界分别取行数或列数
每次找首个满足条件的位置时，反复二分到两界重合：
	若中点满足条件，把右界收至中点；否则移到中点右边继续找
返回 (bottom − top) × (right − left)，若超出 int 则报告溢出
```

## Solution

```java
import java.util.function.IntPredicate;

class Solution {
	public int minArea(int[][] image, int x, int y) {
		if (image.length == 0 || image[0].length == 0) return 0;
		IntPredicate blackRow = r -> {
			for (int pixel : image[r]) if (pixel == 1) return true;
			return false;
		};
		IntPredicate blackColumn = c -> {
			for (int[] row : image) if (row[c] == 1) return true;
			return false;
		};
		int top = first(0, x, blackRow);
		int left = first(0, y, blackColumn);
		int bottom = first(x + 1, image.length, blackRow.negate());
		int right = first(y + 1, image[0].length, blackColumn.negate());
		return Math.multiplyExact(bottom - top, right - left);
	}

	private int first(int lo, int hi, IntPredicate matches) {
		while (lo < hi) {
			int mid = lo + (hi - lo) / 2;
			if (matches.test(mid)) hi = mid;
			else lo = mid + 1;
		}
		return lo;
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public int minArea(int[][] image, int x, int y) {
      // Write your solution here
      if(image.length == 0 || image[0].length == 0) return 0;
  
      int rowNum = image.length, colNum = image[0].length;    // colNum and rowNum 为什么不用-1 
                                                              // 是因为 这里的最后的结果值真的需要取到 bound 之外 来表明 一直到区间外都没有找到合适的列或行
      int left = horizontalSearch(0, y, 0, rowNum, image, 1);
      int right = horizontalSearch(y + 1, colNum, 0, rowNum, image, 0);
      int up = verticalSearch(0, x, left, right, image, 1);
      int down = verticalSearch(x + 1, rowNum, left, right, image, 0);
  
      return (right - left) * (down - up);
    }
    
    private int horizontalSearch(int start, int end, int top, int bottom, int[][] image, int target){
      while(start < end){
        int mid = start + (end - start) / 2;
        int tempTop = top;
        int found = 0;
        while(tempTop < bottom){
          if(image[tempTop++][mid] == 1){
            found = 1;
            break;
          }
        }
        if(target == found) end = mid;
        else start = mid + 1;
      }
      return start;
    }
  
    private int verticalSearch(int start, int end, int left, int right, int[][] image, int target){
      while(start < end){
        int mid = start + (end - start) / 2;
        int tempLeft = left;
        int found = 0;
        while(tempLeft < right){
          if(image[mid][tempLeft++] == 1){
            found = 1;
            break;
          }
        }
        if(target == found) end = mid;
        else start = mid + 1;
      }
      return start;
    }
  }
  
  public class SmallestRectangleEnclosingBlackPixels {
    public int minArea(char[][] image, int x, int y) {
        int row = image.length;
        int col = image[0].length;

        int left = binarySearchLeft(image, 0, y, true);
        int right = binarySearchRight(image, y, col - 1, true);

        int top = binarySearchLeft(image, 0, x, false);
        int bottom = binarySearchRight(image, x, row - 1, false);

        return (right - left + 1) * (bottom - top + 1);
    }

    private int binarySearchLeft(char[][] image, int left, int right, boolean isHor) {
        while (left + 1 < right) {
            int mid = (right - left) / 2 + left;
            if (hasBlack(image, mid, isHor)) {
                right = mid;
            } else {
                left = mid;
            }
        }
        if (hasBlack(image, left, isHor)) {
            return left;
        }
        return right;
    }

    private int binarySearchRight(char[][] image, int left, int right, boolean isHor) {
        while (left + 1 < right) {
            int mid = (right - left) / 2 + left;
            if (hasBlack(image, mid, isHor)) {
                left = mid;
            } else {
                right = mid;
            }
        }
        if (hasBlack(image, right, isHor)) {
            return right;
        }
        return left;
    }

    private boolean hasBlack(char[][] image, int x, boolean isHor) {
        if (isHor) {
            for (int i = 0; i < image.length; i++) {
                if (image[i][x] == '1') return true;
            }
        } else {
            for (int i = 0; i < image[0].length; i++) {
                if (image[x][i] == '1') return true;
            }
        }
        return false;
    }
}
```
