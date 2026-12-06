class Solution {
    public boolean isValid(String s) {
        Stack<Character> symbol = new Stack();
        char[] symbols = s.toCharArray();

        for (Character i : symbols) {
            if (i == '(') {
                symbol.push(')');
            } else if (i == '{') {
                symbol.push('}');
            } else if (i == '[') {
                symbol.push(']');
            } else {
                if (symbol.isEmpty() == true) {
                    return false;
                }

                else if (symbol.isEmpty() == false && symbol.pop() != i) {
                    return false;
                }
            }
        }

        return symbol.isEmpty();
    }
}
