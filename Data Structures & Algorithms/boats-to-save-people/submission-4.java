class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int left=0, right=people.length-1, count=0;
        while(left<=right) {
            if(left==right) {
                count++;
                break;
            }
            int sum = people[left]+people[right];
            if(people[right]==limit) {
                right--;
                count++;
            } else if(people[left]==limit) {
                left++;
                count++;
            } else if(sum==limit) {
                left++;
                right--;
                count++;
            } else if(sum>limit) {
                count++;
                right--;
            } else if(sum<limit) {
                count++;
                left++;
                right--;
            }
        }
        return count;
    }
    
}