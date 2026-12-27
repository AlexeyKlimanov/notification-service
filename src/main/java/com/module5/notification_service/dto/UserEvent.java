package com.module5.notification_service.dto;

import java.time.LocalDateTime;

public record UserEvent(
        Long id,
        String email,
        String name,
        Integer age,
        LocalDateTime createdAt
) {}