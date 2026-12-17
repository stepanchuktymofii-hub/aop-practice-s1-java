package homework.h03;

// advanced
// https://leetcode.com/problems/divisible-and-non-divisible-sums-difference/
public class T2 {
  public int differenceOfSums(int n, int m) {
    int total = n * (n + 1) / 2;
    int k = n / m;
    int divisibleSum = m * k * (k + 1) / 2;
    return total - 2 * divisibleSum;
  }
}
