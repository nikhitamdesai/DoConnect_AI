package com.wipro.util;
 
import java.util.ArrayList;
import java.util.List;
 
public class RecommendationUtil {
 
    public static List<String>
 
    generateRecommendations(
            String tag) {
 
        List<String> list =
                new ArrayList<>();
 
        if (tag.equalsIgnoreCase(
                "java")) {
 
            list.add(
                    "Java Exception Handling");
 
            list.add(
                    "Spring Boot Basics");
 
            list.add(
                    "Collections Framework");
        }
 
        else if (tag.equalsIgnoreCase(
                "react")) {
 
            list.add(
                    "React Hooks Tutorial");
 
            list.add(
                    "React Router Guide");
 
            list.add(
                    "Axios API Integration");
        }
 
        else if (tag.equalsIgnoreCase(
                "sql")) {
 
            list.add(
                    "Joins in SQL");
 
            list.add(
                    "Normalization Concepts");
 
            list.add(
                    "Stored Procedures");
        }
 
        return list;
    }
}
 