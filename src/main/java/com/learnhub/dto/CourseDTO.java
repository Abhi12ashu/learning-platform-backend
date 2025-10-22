package com.learnhub.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class CourseDTO {
    private Long id;
    private String title;
    private String description;
    private String categoryName;
    private String instructorName;
    private String difficulty;
    private Integer durationHours;
    private BigDecimal price;
    private BigDecimal rating;
    private Integer enrolledCount;
    private String thumbnailUrl;
    private Boolean isPublished;
    private LocalDateTime createdAt;
}