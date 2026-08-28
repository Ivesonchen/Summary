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
