package com.sancode.notifications.controller;

import com.sancode.notifications.dto.NotificationDto;
import com.sancode.notifications.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/notification")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    @PostMapping("/send")
    public ResponseEntity<Void> notify(@RequestBody NotificationDto notificationDto) {
        notificationService.save(notificationDto);
        return ResponseEntity.ok().build();
    }
}
