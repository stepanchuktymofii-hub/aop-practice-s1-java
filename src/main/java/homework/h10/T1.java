package homework.h10;

// base
// https://leetcode.com/problems/find-the-k-th-character-in-string-game-i/
public class T1 {
    public char kthCharacter(int k) {
        StringBuilder word = new StringBuilder("a");

        while (word.length() < k) {
            int length = word.length();
            for (int i = 0; i < length; i++) {
                char next = (char) ((word.charAt(i) - 'a' + 1) % 26 + 'a');
                word.append(next);
            }
        }

        return word.charAt(k - 1);
    }
}