package com.project.userTest.User.Service.dto;

import java.util.UUID;

public record FavoriteMusicDTO(
        UUID userId,
        UUID musicId
) {}