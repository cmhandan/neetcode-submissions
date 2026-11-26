class Solution {
public:
    vector<vector<int>> merge(vector<vector<int>>& intervals) {
        
        sort(begin(intervals) , end(intervals));


        vector<vector<int>> result;
        result.push_back(intervals[0]);
        int n = intervals.size();
        for(int i = 1;i<n;i++){
            int startTime = intervals[i][0];
            int endTime = intervals[i][1];

            if(startTime <= result.back()[1]){
                result.back()[0] = min(result.back()[0] , startTime);
                result.back()[1] = max(result.back()[1] , endTime);
            } else {
                result.push_back(intervals[i]);
            }
        }

        return result;
    }
};
