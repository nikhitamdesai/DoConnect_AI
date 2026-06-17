package com.wipro.util;

public class ModerationUtil {
	public static String checkToxicContent(String text) {
		if(text.toLowerCase().contains("abuse")) {
			return "BLOCKED";
		}
		return "ALLOWED";
	}

}
