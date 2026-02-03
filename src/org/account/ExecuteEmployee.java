package org.account;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class ExecuteEmployee {
	public static void main(String[] args) {
		EncapEmploy encap=new EncapEmploy();
		encap.setEmployeeName("harish");
		encap.setEmployeeId(1234);
		EncapEmploy encap1=new EncapEmploy();
		encap1.setEmployeeName("kayal");
		encap1.setEmployeeId(5678);
		EncapEmploy encap2=new EncapEmploy();
		encap2.setEmployeeName("pooja");
		encap2.setEmployeeId(3456);
		 
	System.out.println("user defined list");
	System.out.println("==================");
	
	List<EncapEmploy> li=new ArrayList<>();
	li.add(encap);
	li.add(encap1);
	li.add(encap2);
	
	for(int i=0;i<li.size();i++) {
		EncapEmploy encapEmploy = li.get(i);
		System.out.println(encapEmploy.getEmployeeName());
		System.out.println(encapEmploy.getEmployeeId());
	}
	
		System.out.println("user defined set");
		System.out.println("==================");
		
		Set<EncapEmploy> set=new LinkedHashSet<>();
		set.addAll(li);
		
		for(EncapEmploy s:set) {
			System.out.println(s.getEmployeeName());
			System.out.println(s.getEmployeeId());
		}
		
		System.out.println("user defined map");
		System.out.println("=================");
		
		Map <Integer,EncapEmploy> mp=new LinkedHashMap<>();
		
		mp.put(10,encap);
		mp.put(20,encap1);
		mp.put(30,encap2);
		
		Collection<EncapEmploy> values = mp.values();
		for(EncapEmploy val:values) {
			System.out.println(val.getEmployeeName());
			System.out.println(val.getEmployeeId());
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	
	}
}
