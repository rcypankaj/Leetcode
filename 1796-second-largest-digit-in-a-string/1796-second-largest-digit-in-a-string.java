class Solution {
    public int secondHighest(String s) {
        int max = -1, secMax = -1;
        int n = s.length();
        for (int i = 0; i < n; i++) {
            char currChar = s.charAt(i);
            if (!Character.isDigit(currChar)) continue;
            int num = Character.getNumericValue(currChar);
            max = Math.max(max, num);
        }

        for (int i = 0; i < n; i++) {
            char currChar = s.charAt(i);
            if (!Character.isDigit(currChar)) continue;
            int num = Character.getNumericValue(currChar);
            System.out.println(num+" "+max+" "+secMax);

            if (num < max && num != secMax && num > secMax) {
                secMax = num;
            }
        }
        return secMax;
    }
}