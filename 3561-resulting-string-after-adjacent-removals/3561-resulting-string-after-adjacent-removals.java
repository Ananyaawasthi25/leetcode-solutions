class Solution {
    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();

        for (char ch : s.toCharArray()) {
            int n = stack.length();

            if (n > 0 && isConsecutive(stack.charAt(n - 1), ch)) {
                stack.deleteCharAt(n - 1); // pop
            } else {
                stack.append(ch); // push
            }
        }

        return stack.toString();
    }

    private boolean isConsecutive(char a, char b) {
        return Math.abs(a - b) == 1 || Math.abs(a - b) == 25;
    }
}