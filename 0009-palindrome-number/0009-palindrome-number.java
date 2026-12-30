class Solution {
    public boolean isPalindrome(int x) {

        // Negative numbers palindrome nahi hote
        if (x < 0) {
            return false;
        }

        int original = x;
        int reverse = 0;
// yhan pe condition check jl raha hai 
        while (x != 0) {
            int digit = x % 10;

            reverse = reverse * 10 + digit;

            x = x / 10;
        }

        return original == reverse;
    }
}
// yhan pe result ke sath ans hai 
