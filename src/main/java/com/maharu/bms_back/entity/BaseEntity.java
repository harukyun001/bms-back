package com.maharu.bms_back.entity;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class BaseEntity {
    LocalDateTime createdAt;
    LocalDateTime updatedAt;
}
