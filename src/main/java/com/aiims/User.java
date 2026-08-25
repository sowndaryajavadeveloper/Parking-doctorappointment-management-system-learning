package com.aiims;
import java.util.HashMap;

public class User{

    static boolean isValidAnagram(String s, String t) {

        HashMap < Character, Integer> map = new HashMap <>();
        for (int i =0; i < s.length(); i++){
            char key = s.charAt(i);
            if (map.containsKey(key)) {
                int updateVal = map.get(key)  + 1;
                map.put(key, updateVal);
            } else{
                map.put(key, 1);
            }
        }

        for (int i =0; i < t.length(); i++){
            char key = t.charAt(i);
            if(map.containsKey(key)) {
                int updateVal = map.get(key) - 1;
                if (updateVal == 0){
                    map.remove(key);
                }else{
                    map.put(key, updateVal);
                }
            }else{
                return false;
            }
        }
        return map.isEmpty();
    }

}
