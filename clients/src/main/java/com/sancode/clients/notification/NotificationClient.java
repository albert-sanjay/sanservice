package com.sancode.clients.notification;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(value = "notifications", path = "api/v1/notification")
public interface NotificationClient {

    @PostMapping("/send")
    ResponseEntity<Void> notify(@RequestBody NotificationRequest notificationRequest);

}
