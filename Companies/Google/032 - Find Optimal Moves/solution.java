class Solution {
  public int calculateMoves(int[] arr) {
    int n = arr.length;
    
    int moves = arr[0]; // We need at least arr[0] moves to reach the first element's value
    for (int i = 1; i < n; ++i) {
      // If current element is greater than the previous one,
      // we need extra moves to reach it
      if (arr[i] > arr[i - 1]) {
        moves += (arr[i] - arr[i - 1]);
      }
    }

    return moves;
  }
}
