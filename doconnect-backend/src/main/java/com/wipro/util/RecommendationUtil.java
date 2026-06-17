package com.wipro.util;

import java.util.ArrayList;
import java.util.List;

public class RecommendationUtil {
	public static List<String>recommendByTag(String tag){
		List<String> list=new ArrayList<>();
		if(tag.equalsIgnoreCase("java")) {
			list.add("Spring Boot Basics");
			list.add("Java Exception Handling");
			list.add("Collections Framework");
		}
		return list;
	}

}
