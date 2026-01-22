package practice;

import java.awt.List;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map.Entry;

public class Demo {
	
	public static void main(String[] args) {
		
		ArrayList<Integer> num = new ArrayList<Integer>();             //1.
		
		num.addAll(Arrays.asList(1,2,3,4,5));
		
		System.out.println(num);
		
		
		
		
		ArrayList<String> name = new ArrayList<String>();               //2.
		
		name.addAll(Arrays.asList("krushna","sham","ram","pradeep","mahaveer"));
		
		for(String x : name) {
			System.out.println(x);
		}
		
		
		name.add(1, "Tushar");                                          //3
		
		System.out.println(name);
		
		name.remove(2);                                                 //4
		
		System.out.println(name);
		
		
		System.out.println(name.size());                                //5
		
		
		System.out.println(name.isEmpty());                             //6
		
		System.out.println(name.get(0));                                //7
		
		
		
		HashSet<String> names = new HashSet<String>();
		
		names.addAll(Arrays.asList("java","javascript","react","nextjs","java","Expressjs"));
		
		for(String i : names) {
			System.out.println(i);
		}
		
		System.out.println(names.contains("javascript"));
		
		
		names.remove("react");
		
		System.out.println(names);
		
		System.out.println(names.size());
		
		
		HashMap<Integer, String> Student = new HashMap<Integer, String>();
		
		Student.put(1, "krushna");
		Student.put(2, "mahavir");
		Student.put(3, "pradeep");
		
		for(Entry<Integer, String> entry : Student.entrySet()) {
			System.out.println("key: " + entry.getKey() + "value: " + entry.getValue());
		}
		
		System.out.println(Student.get(1));
		
		
		System.out.println(Student.containsKey(0));
		
		System.out.println(Student.containsValue("pradeep"));
		
		
		System.out.println(Student.remove(3));
		
		System.out.println(Student);
		
		System.out.println(Student.size());
		
		
		
	}
}