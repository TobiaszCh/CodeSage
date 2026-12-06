package com.educator.job;

import com.educator.core.outbox_event.OutboxEventService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OutboxEventJob {

    private final OutboxEventService outboxEventService;

    @Scheduled(fixedDelay = 5000)
    public void processOutbox() {
        outboxEventService.processOutbox();
    }

}
