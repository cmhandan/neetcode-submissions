class Solution {
public:
    int eraseOverlapIntervals(vector<vector<int>>& intervals) {
        int n = intervals.size();
        sort(begin(intervals) , end(intervals),[](auto a , auto b){
            if(a[1] == b[1]){
                return a[0] < b[0];
            }
            return a[1] < b[1];
        });

        int removeInterval = 0;
        int st = intervals[0][0];
        int et = intervals[0][1];
        for(auto val : intervals){
            cout << val[0] << "->" << val[1] << endl;
        }
        for(int i = 1;i<n;i++){
            int startTime = intervals[i][0];
            int endTime = intervals[i][1];

            // let find the overlappign interval
            if(startTime < et){
             removeInterval++;
            } else {
                et = endTime;
            }
        }

        return removeInterval;
    }
};
