class Solution {
public:
    bool hasDuplicate(vector<int>& nums) {
        set<int> st;
        for(auto val:nums){
            if(st.find(val) != st.end()){
                return true;
            }
            st.insert(val);
        }            
        return false;
        
    }
};
