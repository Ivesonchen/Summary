import java.util.*;
import java.util.function.Consumer;

class ChatApp {
    List<String> messages = new ArrayList<>();
    EventBus eventBus = new EventBus();
    Channel channel;

    public ChatApp() {
        this.channel = new Channel(messages);
        registerAllBots(channel, eventBus);
    }

    public void sendMessage(String name, String text) {
        messages.add(String.format("%s: %s", name, text));
        eventBus.publish(new UserMessageEvent(name, text));
    }

    public List<String> getMessages() {
        return new ArrayList<>(messages);
    }

    private void registerAllBots(Channel ctx, EventBus bus) {
        new AwayBot().init(ctx, bus);
        new MeetBot().init(ctx, bus);
        new TacoBot().init(ctx, bus);
    }
}

class Channel {
    List<String> messages;
    Map<String, String> awayMap = new HashMap<>();
    Map<String, Integer> tacoMap = new HashMap<>();

    public Channel(List<String> messages) {
        this.messages = messages;
    }

    public void push(String line) {
        messages.add(line);
    }
}

// ==================== Event ====================
class EventBus {
    Map<Class<?>, List<Consumer<?>>> handlers = new HashMap<>();

    public <E> void subscribe(Class<E> eventType, Consumer<E> handler) {
        if (!handlers.containsKey(eventType)) {
            handlers.put(eventType, new ArrayList<>());
        }
        handlers.get(eventType).add(handler);
    }

    public <E> void publish(E event) {
        Class<?> eventType = event.getClass();
        if (handlers.containsKey(eventType)) {
            List<Consumer<?>> eventHandlers = handlers.get(eventType);
            for (Consumer<?> handler : eventHandlers) {
                @SuppressWarnings("unchecked")
                Consumer<E> typedHandler = (Consumer<E>) handler;
                typedHandler.accept(event);
            }
        }
    }
}

class UserMessageEvent {
    String name;
    String text;

    public UserMessageEvent(String name, String text) {
        this.name = name;
        this.text = text;
    }
}

class AwaySetEvent {
    String name;
    String reason;

    public AwaySetEvent(String name, String reason) {
        this.name = name;
        this.reason = reason;
    }
}

class AwayNotifyEvent {
    String name;
    String reason;

    public AwayNotifyEvent(String name, String reason) {
        this.name = name;
        this.reason = reason;
    }
}

// ==================== Bot ====================
interface Bot {
    void init(Channel context, EventBus eventBus);
}

class AwayBot implements Bot {
    private Channel context;
    private EventBus eventBus;

    @Override
    public void init(Channel context, EventBus eventBus) {
        this.context = context;
        this.eventBus = eventBus;

        eventBus.subscribe(UserMessageEvent.class, this::handleUserMessage);
        eventBus.subscribe(AwayNotifyEvent.class, this::handleAwayNotify);
        eventBus.subscribe(AwaySetEvent.class, this::handleAwaySet);
    }

    private void handleUserMessage(UserMessageEvent event) {
        String text = event.text;
        if (text.startsWith("/away ")) {
            String reason = text.substring(6);
            String name = event.name;

            context.push(String.format("AwayBot: %s is away: %s", name, reason));
            eventBus.publish(new AwaySetEvent(name, reason));
        }
    }

    private void handleAwayNotify(AwayNotifyEvent event) {
        context.push(String.format("AwayBot: %s is away: %s", event.name, event.reason));
    }

    private void handleAwaySet(AwaySetEvent event) {
        context.awayMap.put(event.name, event.reason);
    }
}

class MeetBot implements Bot {
    private Channel context;
    private EventBus eventBus;

    @Override
    public void init(Channel context, EventBus eventBus) {
        this.context = context;
        this.eventBus = eventBus;

        eventBus.subscribe(UserMessageEvent.class, this::handleUserMessage);
    }

    private void handleUserMessage(UserMessageEvent event) {
        String text = event.text;
        if (text.startsWith("/meet ")) {
            String target = text.substring(6);
            String sender = event.name;

            Map<String, String> awayMap = context.awayMap;

            // Check if either participant is away and notify
            if (awayMap.containsKey(target)) {
                eventBus.publish(new AwayNotifyEvent(target, awayMap.get(target)));
            }

            // Announce the meeting
            context.push(
                    String.format("MeetBot: Google Meet with @%s, and %s starting at /abc-def-123", sender, target));

            // Mark both as away
            eventBus.publish(new AwaySetEvent(sender, String.format("@%s may be in a meeting right now", sender)));
            eventBus.publish(new AwaySetEvent(target, String.format("@%s may be in a meeting right now", target)));
        }
    }
}

class TacoBot implements Bot {
    private Channel context;

    @Override
    public void init(Channel context, EventBus eventBus) {
        this.context = context;

        eventBus.subscribe(UserMessageEvent.class, this::handleUserMessage);
    }

    private void handleUserMessage(UserMessageEvent event) {
        String text = event.text;
        if (text.startsWith("/givetaco ")) {
            String[] parts = text.split(" ");
            if (parts.length >= 2) {
                String recipient = parts[1];
                String giver = event.name;

                int tacoCount = 1;
                if (parts.length >= 3) {
                    tacoCount = Integer.parseInt(parts[2]);
                }

                Map<String, Integer> tacoMap = context.tacoMap;
                int currentTacos = 0;
                if (tacoMap.containsKey(recipient)) {
                    currentTacos = tacoMap.get(recipient);
                }

                int newTacos = currentTacos + tacoCount;
                tacoMap.put(recipient, newTacos);

                String tacoWord = tacoCount == 1 ? "taco" : "tacos";
                String totalTacoWord = newTacos == 1 ? "taco" : "tacos";
                context.push(String.format("TacoBot: @%s gave %s %d %s. %s now has %d %s.", giver, recipient, tacoCount,
                        tacoWord, recipient, newTacos, totalTacoWord));
            }
        }
    }
}

public class Solution {
    public static void main(String[] args) {
        test1();
        test2();
    }

    private static void test1() {
        System.out.println("===== Test 1 =====");
        ChatApp app = new ChatApp();

        app.sendMessage("Alice", "Hello");
        app.sendMessage("Bob", "Hi");
        app.sendMessage("Alice", "Nice job on your presentations");
        app.sendMessage("Cindy", "/givetaco @justin");
        app.sendMessage("Bob", "/givetaco @justin 2");
        app.sendMessage("Alice", "Bob let's meet");
        app.sendMessage("Bob", "/meet Alice");
        app.sendMessage("David", "/away out for lunch");
        app.sendMessage("Emily", "Anyone around?");
        app.sendMessage("Frank", "/meet David");

        System.out.println(app.getMessages());
        // Expected: ["Alice: Hello",
        // "Bob: Hi",
        // "Alice: Nice job on your presentations",
        // "Cindy: /givetaco @justin",
        // "TacoBot: @Cindy gave @justin 1 taco. @justin now has 1 taco.",
        // "Bob: /givetaco @justin 2",
        // "TacoBot: @Bob gave @justin 2 tacos. @justin now has 3 tacos.",
        // "Alice: Bob let's meet",
        // "Bob: /meet Alice",
        // "MeetBot: Google Meet with @Bob, and Alice starting at /abc-def-123",
        // "David: /away out for lunch",
        // "AwayBot: David is away: out for lunch",
        // "Emily: Anyone around?",
        // "Frank: /meet David",
        // "AwayBot: David is away: out for lunch",
        // "MeetBot: Google Meet with @Frank, and David starting at /abc-def-123"]
    }

    private static void test2() {
        System.out.println("\n===== Test 2 =====");
        ChatApp app = new ChatApp();

        app.sendMessage("Alice", "/away on vacation");
        app.sendMessage("Bob", "/away sick today");
        app.sendMessage("Charlie", "/meet Alice");
        app.sendMessage("David", "Hello everyone");
        app.sendMessage("Eve", "/meet Bob");

        System.out.println(app.getMessages());
        // Expected: ["Alice: /away on vacation",
        // "AwayBot: Alice is away: on vacation",
        // "Bob: /away sick today",
        // "AwayBot: Bob is away: sick today",
        // "Charlie: /meet Alice",
        // "AwayBot: Alice is away: on vacation",
        // "MeetBot: Google Meet with @Charlie, and Alice starting at /abc-def-123",
        // "David: Hello everyone",
        // "Eve: /meet Bob",
        // "AwayBot: Bob is away: sick today",
        // "MeetBot: Google Meet with @Eve, and Bob starting at /abc-def-123"]
    }
}
