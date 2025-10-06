package com.sancode.notifications.service;

import com.sancode.notifications.dto.NotificationDto;
import com.sancode.notifications.mapper.NotificationDtoMapper;
import com.sancode.notifications.models.Notification;
import com.sancode.notifications.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificationService {
    private final NotificationRepository notificationRepository;
    private final NotificationDtoMapper notificationDtoMapper;

    public NotificationDto save(NotificationDto notificationDto) {
        Notification notification = notificationDtoMapper.toEntity(notificationDto);
        return notificationDtoMapper.toDto(notificationRepository.save(notification));
    }
}
