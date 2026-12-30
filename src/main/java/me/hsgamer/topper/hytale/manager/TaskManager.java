package me.hsgamer.topper.hytale.manager;

import me.hsgamer.topper.agent.core.Agent;
import me.hsgamer.topper.hytale.TopperPlugin;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class TaskManager {
    private final TopperPlugin plugin;

    public TaskManager(TopperPlugin plugin) {
        this.plugin = plugin;
    }

    public Agent createTaskAgent(Runnable runnable, long delayMillis) {
        long finalDelayMillis = delayMillis <= 0 ? 1000 : delayMillis;
        return new Agent() {
            private ScheduledFuture<?> scheduledFuture;

            @Override
            public void start() {
                scheduledFuture = plugin.getTaskRegistry().scheduleAtFixedRate(runnable, finalDelayMillis, finalDelayMillis, TimeUnit.MILLISECONDS);
            }

            @Override
            public void stop() {
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(true);
                }
            }
        };
    }
}
