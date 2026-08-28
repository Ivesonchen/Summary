import java.util.*;

class Solution {
    public int[][] transpose(int[][] matrix, int numThreads) {
          int n = matrix.length;
          int workers = Math.min(numThreads, n - 1);
          Thread[] threads = new Thread[workers];

          for (int t = 0; t < workers; t++) {
              final int tid = t;
              threads[t] = new Thread(() -> {
                  for (int i = tid; i < n - 1; i += workers) {
                      for (int j = i + 1; j < n; j++) {
                          int temp = matrix[i][j];
                          matrix[i][j] = matrix[j][i];
                          matrix[j][i] = temp;
                      }
                  }
              });
              threads[t].start();
          }

          for (Thread thread : threads) {
              try {
                  thread.join();
              } catch (InterruptedException e) {
                  Thread.currentThread().interrupt();
                  throw new RuntimeException(e);
              }
          }

          return matrix;
      }
}
