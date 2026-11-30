class Solution {
    public String solution(String my_string) {
        
        int x = my_string.length();
        String answer = "";
        
        for(int i= 0; i < x; i++){
            answer += my_string.charAt(x-1-i);
        }
        
        return answer;
    }
}