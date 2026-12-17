/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public boolean canAttendMeetings(List<Interval> intervals) {
        Collections.sort(intervals, (a,b) -> a.start-b.start);
        List<Interval> result = new ArrayList<>();
        for(Interval interval : intervals) {
            System.out.println("Start: " + interval.start + " End: " + interval.end + " size: " + result.size());
            if(result.isEmpty()) {
                result.add(interval);
            } else if (result.get(result.size()-1)!=null && result.get(result.size()-1).end > interval.start){
                return false;
            } else {
                result.add(interval);
            }
        }
        return true;
    }
}
