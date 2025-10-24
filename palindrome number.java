class Solution {
    public boolean isPalindrome(int x) {
        Number a = x;
        String b = a.toString();
        int stringSize = b.length();
        ArrayList<Character> arraylist = new ArrayList<>();
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < stringSize; i++) {
            arraylist.add(b.charAt(i));
            stack.push(b.charAt(i));
        }

        for (int j = 0; j < stringSize; j++) {
            if (stack.pop() != arraylist.get(j)) {
                return false;
            }
        }

        return true;

    }
}
