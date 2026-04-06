package com.task.aoptask2.dto;

import lombok.Data;

import java.util.List;

@Data
public class OrderRequestDto {

    private List<Long> productIdList;

}
