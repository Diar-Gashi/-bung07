package task01;

import java.util.*;
import java.util.Map.Entry;

import de.tha.prog2.tools.TextProvider;

public class AnalyzeText {
	public <T> void countChars(Map<Character, Integer> map, TextProvider provider) {

		for (String line : provider) {
			String lower = line.toLowerCase();
			char[] arr = lower.toCharArray();
			for (int i = 0; i < arr.length; i++) {
				if (arr[i] >= 'a' && arr[i] <= 'z') {
				map.put(arr[i],map.getOrDefault(arr[i], 0)+1);
				
				}

			}

		}
		TreeMap<Character, Integer> reversed = new TreeMap<>(Comparator.reverseOrder());
		reversed.putAll(map);
		System.out.println(reversed);
		TreeMap<Character, Integer> normal = new TreeMap<>(Comparator.naturalOrder());
		normal.putAll(map);
		System.out.println(normal);
		int num =Collections.max(map.values());
		char sol= ' ';
		for (Entry<Character, Integer> entry : map.entrySet()) {
			Character key = entry.getKey();
			Integer val = entry.getValue();
			if (val==num) {
				sol = key;
			}
			
		}
		System.out.println("aufigster Buchstabe: " + sol + " ("+ num + ")");
		
		
	}
	
}
