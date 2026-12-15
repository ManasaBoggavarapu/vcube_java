package myfirstcorejavaproject.Collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MergedList {

	public static void main(String[] args) {
		List<Integer> li=new ArrayList<>();
		li.add(1);
		li.add(3);
		li.add(5);
		
		List<Integer> li2=new ArrayList<>();
		li.add(2);
		li.add(4);
		li.add(6);
		
		List<Integer> merged=new ArrayList<>();
		merged.addAll(li);
		//System.out.println(merged);
		//merged.addAll(li2);
		//System.out.println(merged);
		 
		Collections.sort(merged);
		System.out.println("merged list is:"+merged);
		
	}

}

