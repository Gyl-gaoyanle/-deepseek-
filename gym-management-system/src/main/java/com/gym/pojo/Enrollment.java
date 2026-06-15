package com.gym.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Enrollment {

    private Integer orderId;
    private Integer memberAccount;
    private Integer courseId;
    private String enrollTime;
    private String orderStatus;
    private String memberName;
    private String courseName;
}
