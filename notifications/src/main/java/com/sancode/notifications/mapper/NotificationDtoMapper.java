package com.sancode.notifications.mapper;

import com.sancode.notifications.dto.NotificationDto;
import com.sancode.notifications.models.Notification;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface NotificationDtoMapper {
    public NotificationDto toDto(Notification notification);
    public Notification toEntity(NotificationDto notificationDto);
}
