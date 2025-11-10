package javaCollections;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class MapTest {
	public static void main(String[] args) {
		//subject-marks
		
//		Map<String,Integer> map=new HashMap<>();
//		Map<String,Integer> map=new TreeMap<>();
		Map<String,Integer> map=new LinkedHashMap<>();
		
		
		map.put("Nepali", 80);
		map.put("Math", 90);
		map.put("Science", 44);
		map.put("Computer", 56);
		
		
		System.out.println(map);
		System.out.println(map.keySet());
		System.out.println(map.values());
		int totalMarks=0;
		for(String key:map.keySet()) {
			System.out.println(key+" = "+map.get(key));
			totalMarks=totalMarks+map.get(key);
			
		}
		System.out.println(totalMarks);
		
		
	}

}
