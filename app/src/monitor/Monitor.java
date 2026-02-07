package monitor;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Monitor {

    private boolean running = true;
    private List<String> logs = new ArrayList<>();

    public void startMonitoring() {
        new Thread(() -> {
            while (running) {
                try {
                    Process p = Runtime.getRuntime().exec("tasklist");
                    BufferedReader br = new BufferedReader(
                            new InputStreamReader(p.getInputStream()));

                    String line;
                    while ((line = br.readLine()) != null) {
                        if (line.endsWith(".exe")) {
                            logs.add(LocalTime.now() + " - " + line.split(" ")[0]);
                        }
                    }
                    Thread.sleep(30000);
                } catch (Exception ignored) {}
            }
        }).start();
    }

    public void stopMonitoring() {
        running = false;
    }

    public List<String> getLogs() {
        return logs;
    }
}
