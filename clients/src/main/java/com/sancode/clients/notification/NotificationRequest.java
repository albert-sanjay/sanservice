package com.sancode.clients.notification;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class NotificationRequest {
    private long id;
    private long toCustomerId;
    private String toCustomerEmail;
    private String sender;
    private String message;
    private LocalDateTime sentAt;

}
