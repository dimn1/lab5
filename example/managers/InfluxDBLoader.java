package org.example.managers;

import com.influxdb.v3.client.InfluxDBClient;
import com.influxdb.v3.client.Point;


import java.time.Instant;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class InfluxDBLoader {
    private final ScheduledExecutorService scheduler;
    private CommandManager commandManager;

    public InfluxDBLoader(CommandManager commandManager){
        this.scheduler = Executors.newSingleThreadScheduledExecutor();
        this.commandManager = commandManager;
    }

    public void writeiInDB() {
        String host = "http://localhost:8181";
        char[] token = "apiv3_F-jxmjFrM_RZbFfN74WPEpWWqUb4r5qm_dCOCpul2wnd_aIJG9dxoV1j0wuQ6ak7qwl87LAeStal9DYWsxzHzg".toCharArray();
        String database = "my-bucket";

        scheduler.scheduleAtFixedRate(() -> {
            try (InfluxDBClient client = InfluxDBClient.getInstance(host, token, database)) {
                commandManager.getCommands().forEach((key, element) -> {
                    Point point = Point.measurement("Metrics")
                            .setTag("Command", element.getName())
                            .setField("success", element.getMetricsManager().getSuccessCount())
                            .setField("failure", element.getMetricsManager().getFailureCount())
                            .setField("avgTime", element.getMetricsManager().getAverageTime())
                            .setTimestamp(Instant.now());
                    client.writePoint(point);
                });
            } catch (Exception e) {
                System.err.println("Failed to write data");
                e.printStackTrace();
            }
        }, 0, 30, TimeUnit.SECONDS);
    }

    public void stopFlushing() {
        scheduler.shutdown();
        try {
            if (!scheduler.awaitTermination(5, TimeUnit.SECONDS)) {
                scheduler.shutdownNow();
            }
        } catch (InterruptedException e) {
            scheduler.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}