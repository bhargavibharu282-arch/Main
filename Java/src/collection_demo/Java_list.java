package collection_demo;

import java.util.ArrayList;

public class Java_list {

	public static void main(String[] args) {
	ArrayList<Integer> al = new ArrayList<>();
	al.add(1);
	al.add(2);
	al.add(3);

	System.out.println(al);
	System.out.println(al.size());//size define panrom

	for(Integer x : al) {
		System.out.println(x);//vertical method panrom
		
		al.set(2, 5);
		System.out.println(al);// Set method
		
		System.out.println(al.get(1));
		System.out.println(al);
		
		
	
		
		
				
	
	
	
	
	}
	}

}
