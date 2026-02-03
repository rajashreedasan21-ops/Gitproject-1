package org.account;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class ExecutionPOJO {
	public static void main(String[] args) {
		EncapPOJO encap=new EncapPOJO();
		encap.setCustomerId(456);
		encap.setPassword("bob@123");
		EncapPOJO encap1=new EncapPOJO();
		encap1.setCustomerId(345);
		encap1.setPassword("ram@123");
		EncapPOJO encap2=new EncapPOJO();
		encap2.setCustomerId(789);
		encap2.setPassword("mary@123");
		EncapPOJO encap3=new EncapPOJO();
		encap3.setCustomerId(123);
		encap3.setPassword("alice@123");
		
		
		System.out.println("user defined list");
		System.out.println("=================");
		
		List<EncapPOJO> li=new ArrayList<>();
		li.add(encap);
		li.add(encap1);
		li.add(encap2);
		li.add(encap3);
		
		for( int i=0;i<li.size();i++) {
			EncapPOJO encapPOJO = li.get(i);
			System.out.println(encapPOJO.getCustomerId());
			System.out.println(encapPOJO.getPassword());
			
			
		}
		System.out.println("user defined set");
		System.out.println("===============");
		
		Set<EncapPOJO> s=new LinkedHashSet<>();
		s.addAll(li);
		
		for(EncapPOJO set:s) {
			System.out.println(set.getCustomerId());
			System.out.println(set.getPassword());
		}
		
		System.out.println("user defined map");
		System.out.println("===========");
		
		Map<Integer,EncapPOJO> mp=new LinkedHashMap<>();
		 mp.put(10,encap);
		 mp.put(20,encap1);
		 mp.put(30,encap2);
		 mp.put(40,encap3);
		 
		 Collection<EncapPOJO> values = mp.values();
		 for(EncapPOJO val:values) {
			 System.out.println(val.getCustomerId());
			 System.out.println(val.getPassword());
		 }
		 
		
		
		
		
		
		
		
		
		
	}
	
		
}
