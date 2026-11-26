class Solution {
public:
    vector<vector<int>> merge(vector<vector<int>>& intervals) {
        // sort interval based on the end time

        sort(begin(intervals) , end(intervals));

        vector<vector<int>> rslt;

        int n = intervals.size();
        rslt.push_back(intervals[0]);
        for(int i = 1;i<n;i++){
            int stTime = intervals[i][0];
            int endTime = intervals[i][1];
            if(stTime > rslt.back()[1]){
                // non overlapping huna ko lagi endtime > starttime ra starttime < 
                rslt.push_back(intervals[i]);
            } else {
                rslt.back()[0] = min(rslt.back()[0] , stTime);
                rslt.back()[1] = max(rslt.back()[1] , endTime);
            }
        }

        return rslt;
    }
};
