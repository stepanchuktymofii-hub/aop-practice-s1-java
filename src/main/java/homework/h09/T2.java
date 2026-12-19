package homework.h09;

// advanced
// https://leetcode.com/problems/kids-with-the-greatest-number-of-candies/
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class T2 {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int max = Arrays.stream(candies).max().getAsInt();

        return Arrays.stream(candies)
                .mapToObj(c -> c + extraCandies >= max)
                .collect(Collectors.toList());
    }
}