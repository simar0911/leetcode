package LeetCode.ArraysandHashing;

import java.util.HashSet;
import java.util.Set;

public class HappyNumber {
    public boolean isHappy(int n) {
        Set<Integer> seen = new HashSet<>();
        
        while (n != 1 && !seen.contains(n)){
            seen.add(n);
            n = sumOfSquare(n);
        }
        return n == 1;
    }

    private int sumOfSquare(int num){
        int sum = 0;
        while(num > 0){
            int digit = num % 10;
            sum = sum + digit * digit;
            num = num / 10;
        }
        return sum;
    }
}
