package com.mukundagroup.CollectionsDemo;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ListInterfaceImpl {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<String> names = new ArrayList();
		
		names.add("Mahendra Chennaipalem");
		names.add("Lokshitha Jaanvi Chennaipalem");
		names.add("Jatinjay Mukundh Chennaipalem");
		
		//using iterator
				Iterator<String> itr=names.iterator();// returns the ArrayList object			
				while(itr.hasNext()) {
					  System.out.println(itr.next());
				}
		
		names.remove(0);
		
		// Using for-each loop
		for(String name:names) {
	        System.out.println(name);
         }
		
		
		
	}

}
