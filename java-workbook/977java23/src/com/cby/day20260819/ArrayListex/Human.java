package com.cby.day20260819.ArrayListex;
import java.util.ArrayList;
import java.util.Iterator;
import com.cby.day20260819.ex.Person;


public class Human {

	public static void main(String[] args) {
		ArrayList<Person> personList = new ArrayList<>();
		
		personList.add(new Person("Alice", 25));
		personList.add(new Person("Bob", 30));
		personList.add(new Person("Charlie", 22));
		
		System.out.println("ArrayList 목록:");
		for(Person person : personList) {
			System.out.println(person);
		}
		
		System.out.println("---------------------------------");
		
		personList.add(1, new Person("David", 28));
		
		System.out.println("수정된 목록");
		for (Person person : personList) {
			System.out.println(person);
		}
		System.out.println("---------------------------------");
		
		personList.remove(2);
		System.out.println("삭제된 목록");
		for(Person person : personList) {
			System.out.println(person);
		}
		System.out.println("---------------------------------");
		
		personList.set(0, new Person("Eva", 35));
		System.out.println("수정된 목록:");
		for(Person person : personList) {
			System.out.println(person);
		}
		System.out.println("---------------------------------");
		
		Iterator<Person> iter = personList.iterator();
		while (iter.hasNext()) {
			System.out.print(iter.next());
		}
	}

}
