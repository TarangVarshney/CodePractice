package practice.common;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class JsonFlatner {
    public static void main(String[] args) {
        ObjectMapper ob = new ObjectMapper();
        Map<String, Object> map = new HashMap<>();
        Map<String, Object> cmap = new HashMap<>();
        cmap.put("c", 1);
        Map<String, Object> bmap = new HashMap<>();
        bmap.put("b", cmap);
        map.put("a", bmap);
        map.put("d",2);
        Map<String, Object> res = new LinkedHashMap<>();
        jsonFlatner(map, "", res);
        System.out.print(res);
    }

    private static void jsonFlatner(Map<String, Object> map, String prefix, Map<String, Object> res) {
        for(Map.Entry<String, Object> entry :map.entrySet()) {
            String newKey = prefix.isEmpty() ? entry.getKey() : prefix+"."+entry.getKey();
            if(entry.getValue() instanceof Map){
                jsonFlatner((Map<String, Object>) entry.getValue(), newKey, res);
            } else {
                res.put(newKey, entry.getValue());
            }
        }
    }
}
