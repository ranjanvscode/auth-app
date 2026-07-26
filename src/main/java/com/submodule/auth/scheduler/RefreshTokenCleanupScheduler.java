package com.submodule.auth.scheduler;

import com.submodule.auth.service.RefreshTokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RefreshTokenCleanupScheduler {

    private final RefreshTokenService refreshTokenService;

    @Scheduled(cron = "0 0 2 * * *") // Runs every once a day at 2:00 AM.
    public void cleanupExpiredTokens() {
        refreshTokenService.deleteExpiredTokens();
    }
}