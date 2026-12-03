import java.io.*;
import java.util.*;

class Solution {
    public int[] solution(long n) {
        StringBuffer sb = new StringBuffer(Long.toString(n));
        
        int x = sb.length();
            
        int[] answer = new int[x];
        
        for(int i = 0; i< x; i++){
            answer[i] = sb.charAt(x-1-i)- '0';
        }
        
        return answer;
    }
}