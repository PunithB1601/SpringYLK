package com.dcl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Vector;

public class Demo {

	public static void main(String[] args) {
		List<String> students=new ArrayList<>();
		
		
		students.addAll(Arrays.asList("Manju", "Ramu", "Priya","Rao","Priya"));
		
		System.out.println("==for-loop==");
		for(int i=0;i<students.size();i++) {
			System.out.println(students.get(i));
		}
		
		System.out.println("==enhanced-for-loop==");
		for(String s:students) {
			System.out.println(s);
		}
		
		System.out.println("==Iterator==");
		Iterator<String> it=students.iterator();
		
		while(it.hasNext()) { //until and unless hasNext() returns true keep on looping
			String a=it.next();
			System.out.println(a);
		}
		
		System.out.println("==ListIterator==");
		ListIterator<String> li=students.listIterator();
		
		while(li.hasNext()) {
			System.out.println(li.next());
		}
		while(li.hasPrevious()) {
			System.out.println(li.previous());
		}
		
		System.out.println("===forEach()===");
		students.forEach(s->System.out.println(s));
		
		students.add(3, "Archana");
		System.out.println(students);
		
		List i=new Vector();
		i.add(1);
		i.add("Raju");
	}
}
