package homework.h07;

// advanced
// https://leetcode.com/problems/number-of-steps-to-reduce-a-number-to-zero/
public class T2 {
    public int numberOfSteps(int num) {
        if (num == 0) {
            return 0;
        }
        return 31 - Integer.numberOfLeadingZeros(num) + Integer.bitCount(num);
    }
}