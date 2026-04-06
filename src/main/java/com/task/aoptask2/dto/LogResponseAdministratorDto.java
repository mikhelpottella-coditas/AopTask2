package com.task.aoptask2.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LogResponseAdministratorDto {
    String methodName;
    String duration;
    String timeStamp;


}
