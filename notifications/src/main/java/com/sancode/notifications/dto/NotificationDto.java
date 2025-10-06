package com.sancode.notifications.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class NotificationDto {
    private long id;
    private long toCustomerId;
    private String toCustomerEmail;
    private String sender;
    private String message;
    private LocalDateTime sentAt;
}
