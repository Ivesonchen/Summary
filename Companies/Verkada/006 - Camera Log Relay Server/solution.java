import java.util.*;

class CameraLogServer {
    private final Deque<String> commandQueue;
    private final Deque<String> logQueue;

    public CameraLogServer() {
        this.commandQueue = new ArrayDeque<>();
        this.logQueue = new ArrayDeque<>();
    }

    public synchronized String getLogs(int time) {
        commandQueue.offer("GET_LOGS " + time);

        String log = logQueue.poll();
        if (log == null) {
            return "";
        }
        return log;
    }

    public synchronized void sendLog(String log) {
        logQueue.offer(log);
    }

    public synchronized String pollForCommand() {
        String command = commandQueue.poll();
        if (command == null) {
            return "";
        }
        return command;
    }
}
