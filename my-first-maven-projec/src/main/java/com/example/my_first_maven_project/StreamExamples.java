package com.example.my_first_maven_project;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import org.testng.annotations.Test;
public class StreamExamples {
	//@Test
	public  void regular() {
		List<String> aList = new ArrayList<String>();
		aList.add("Ashwin");
		aList.add("Akhira");
		aList.add("Swetha");
		aList.add("Ram");
		aList.add("Sita");
		aList.add("Siva");
		Long s = aList.stream().count();
		System.out.println(s);
		for(int i=0;i<aList.size();i++)
		{
			if(aList.get(i).length()==4)
			{
				System.out.println(aList.get(i));
			}
		}
	}
	@Test
	public void streamFilter()
	{
		List<String> aList = new ArrayList<String>();
		aList.add("Ashwin");
		aList.add("Akhira");
		aList.add("Swetha");
		aList.add("Ram");
		aList.add("Sita");
		aList.add("Siva");
		Long c = aList.stream().filter(s->s.startsWith("A")).count();
		System.out.println(c);
	}
}
