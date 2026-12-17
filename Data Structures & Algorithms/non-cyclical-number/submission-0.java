class Solution {
    public boolean isHappy(int n) {
        HashSet<Integer> numberSet = new HashSet<>();
        while(n!=1) {
            if(numberSet.contains(n)) {
                return false;
            } 
             numberSet.add(n);
             n = squareOfDigits(n);
        }
        return true;
    }

    private int squareOfDigits(int n) {
        int squareNumber = 0;
        while(n>0) {
            int lastDigit = n%10;
            squareNumber = squareNumber + (lastDigit*lastDigit);
            n/=10; 
        }
        return squareNumber;
    }
}
