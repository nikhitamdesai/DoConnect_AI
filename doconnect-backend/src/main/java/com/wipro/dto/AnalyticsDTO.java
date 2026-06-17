package com.wipro.dto;
 
import lombok.*;
 
@Data
@NoArgsConstructor
@AllArgsConstructor
 
public class AnalyticsDTO {
 
    private long totalUsers;
 
    private long totalQuestions;
 
    private long totalMessages;
 
    private long blockedContent;
}