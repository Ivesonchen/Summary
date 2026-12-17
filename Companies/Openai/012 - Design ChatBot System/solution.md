# Design ChatBot System

| Field | Value |
| --- | --- |
| Company | Openai |
| Difficulty | HARD |
| Topics | DESIGN |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/openai/coding-questions/69190ae16723130c5456345b/practice?questionId=69190b156723130c5456345c |

## Problem

You are building a chat system that supports human users and automated bots. Users can send messages to a shared channel, which may contain multiple users and multiple bots. Bots can respond to specific commands.

The system must be **extensible** so new bot types can be added without modifying existing logic. For simplicity, you can assume there's only one shared channel in the system.

You need to implement the `ChatApp` class, which is responsible for managing channels and processing messages. When a user sends a message, the message should first be added to the channel's message log. After that, each bot may react to the message and add its own output to the same log.

The system must support the following three bot types:

- **`AwayBot`**: Records that a user is away in that specific channel

   * Triggered when a message starts with `"/away "`.
   * Adds the message:
     `"AwayBot: <user> is away: <reason>"`.

- **`TacoBot`**: Gives tacos from one user to another

   * Triggered with the command: `"/givetaco @<recipient> <count>"`.
   * If `<count>` is not provided, it defaults to `1`.
   * Tracks taco totals **per user, per channel**.
   * Adds a message reflecting the updated count, using the correct singular or plural form, such as:

     * `"TacoBot: @<giver> gave @<recipient> 1 taco. @<recipient> now has 1 taco."`
     * `"TacoBot: @<giver> gave @<recipient> 2 tacos. @<recipient> now has 3 tacos."`

- **`MeetBot`**: Sets up a one-on-one meeting and marks the involved users as away

   * Triggered by: `"/meet <targetUser>"`.
   * This bot works together with `AwayBot` in the following way:

     1. If `<targetUser>` is currently away, `AwayBot` must output its away message first, for example:
        `"AwayBot: <targetUser> is away: <reason>"`.
     2. After the optional `AwayBot` output, MeetBot adds its own message:
        `"MeetBot: Google Meet with @<sender>, and <targetUser> starting at /abc-def-123"`.
     3. Finally, it marks both the `<sender>` and `<targetUser>` as away in that channel, using the reason `"@<user> may be in a meeting right now"`.

Implement the `ChatApp` class:

-   `ChatApp()`
    Initializes the chat system.
-   `void sendMessage(String name, String text)`
    A user specified by `name` sends a message with `text` content to the `channel`. This action may trigger responses from one or more bots.
-   `List<String> getMessages()`
    Returns a list of all messages from the channel, in the **exact order** they were processed. This includes both user-sent messages and bot-generated responses.

**Constraints:**
* Bot command messages (e.g., `"/away"`, `"/meet"`, `"/givetaco"`) are guaranteed to be in a valid format if they match the command prefix.
* The total number of calls to `sendMessage` will be between 0 and 1000.

**Example:**

> **Input:**
> ["ChatApp", "sendMessage", "sendMessage", "sendMessage", "sendMessage", "sendMessage", "sendMessage", "sendMessage", "sendMessage", "sendMessage", "sendMessage", "getMessages"]
>
>[[], ["general", "Alice", "Hello"], ["general", "Bob", "Hi"], ["general", "Alice", "Nice job on your presentations"], ["general", "Cindy", "/givetaco @justin"], ["general", "Bob", "/givetaco @justin 2"], ["general", "Alice", "Bob let's meet"], ["general", "Bob", "/meet Alice"], ["general", "David", "/away out for lunch"], ["general", "Emily", "Anyone around?"], ["general", "Frank", "/meet David"], []]
>
> **Output:**
> [null, null, null, null, null, null, null, null, null, null, null,
&nbsp;&nbsp;["Alice: Hello",
&nbsp;&nbsp;&nbsp;"Bob: Hi",
 &nbsp;&nbsp;&nbsp;"Alice: Nice job on your presentations",
 &nbsp;&nbsp;&nbsp;"Cindy: /givetaco @justin",
 &nbsp;&nbsp;&nbsp;"TacoBot: @Cindy gave @justin 1 taco. @justin now has 1 taco.",
 &nbsp;&nbsp;&nbsp;"Bob: /givetaco @justin 2",
 &nbsp;&nbsp;&nbsp;"TacoBot: @Bob gave @justin 2 tacos. @justin now has 3 tacos.",
 &nbsp;&nbsp;&nbsp;"Alice: Bob let's meet",
 &nbsp;&nbsp;&nbsp;"Bob: /meet Alice",
 &nbsp;&nbsp;&nbsp;"MeetBot: Google Meet with @Bob, and Alice starting at /abc-def-123",
 &nbsp;&nbsp;&nbsp;"David: /away out for lunch",
 &nbsp;&nbsp;&nbsp;"AwayBot: David is away: out for lunch",
 &nbsp;&nbsp;&nbsp;"Emily: Anyone around?",
 &nbsp;&nbsp;&nbsp;"Frank: /meet David",
 &nbsp;&nbsp;&nbsp;"AwayBot: David is away: out for lunch",
 &nbsp;&nbsp;&nbsp;"MeetBot: Google Meet with @Frank, and David starting at /abc-def-123"]]
>
> **Explanation:**
> - `ChatApp chatApp = new ChatApp();`
> - `chatApp.sendMessage("Alice", "Hello");` // Message added.
> - `chatApp.sendMessage("Bob", "Hi");`
> - `chatApp.sendMessage("Alice", "Nice job on your presentations");`
> - `chatApp.sendMessage("Cindy", "/givetaco @justin");` // Triggers TacoBot. @justin's "general" count is 1.
> - `chatApp.sendMessage("Bob", "/givetaco @justin 2");` // Triggers TacoBot. @justin's "general" count is 3.
> - `chatApp.sendMessage("Alice", "Bob let's meet");`
> - `chatApp.sendMessage("Bob", "/meet Alice");` // Triggers MeetBot. Alice is not away.
> - `chatApp.sendMessage("David", "/away out for lunch");` //  Triggers AwayBot. David is now away.
> - `chatApp.sendMessage("Emily", "Anyone around?");`
> - `chatApp.sendMessage("Frank", "/meet David");` Triggers MeetBot. David is away, so AwayBot responds first, then MeetBot.
> - `chatApp.getMessages();` // Returns the 16 messages from the "general" channel as shown above.

## 推荐算法

**先写用户日志，再按事件分发指令并同步更新频道状态**

机器人共享一个频道的离开原因表、赠送累计表和日志。用事件区分用户发言、离开提醒和状态修改，机器人回复就不会再次触发用户指令。会面指令先读旧原因再更新两人状态，日志才不会提前显示新原因。按接口只管理一个频道。

设有 U 个用户，日志 M 行共 S 个字符，一次涉及 L 个字符。固定三种机器人时，发送平均摊还时间 O(L+1)，读取日志副本时间和额外空间 O(M)，总存储空间 O(S+U)。

## 伪代码

```text
建立频道和日志，登记 AwayBot、MeetBot、TacoBot 各自要处理的事件
发送时先追加「姓名: 原文」，再把这次用户发言分发给机器人
    以 /away 加空格开头时，追加离开提示，再保存发言者的原因
    以 /meet 加空格开头时，取出对方名字
        若对方已离开，先让 AwayBot 用原原因追加提醒
        追加 MeetBot 的会面消息，再分别将两人的原因改为本人可能正在开会
    以 /givetaco 加空格开头时，读取收件人和数量，数量省略则用 1
        更新收件人累计量，分别按本次量和累计量选择 taco 或 tacos，追加通知
读取时按原顺序返回日志列表的副本
```

## Solution

```java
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
```
