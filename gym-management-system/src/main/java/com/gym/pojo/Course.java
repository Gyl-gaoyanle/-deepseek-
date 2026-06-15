package com.gym.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Course {

    private Integer courseId;
    private String courseName;
    private String coachName;
    private String courseTime;
    private String courseLocation;
    private Integer maxCapacity;
    private Integer enrolledCount;
    private BigDecimal coursePrice;
    private String courseStatus;
    private String courseMessage;
}
