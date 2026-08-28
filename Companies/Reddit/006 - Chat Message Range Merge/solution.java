import java.util.*;

class Message {
    int id;
    String content;

    public Message(int id, String content) {
        this.id = id;
        this.content = content;
    }

    @Override
    public String toString() {
        return "[" + id + ": " + content + "]";
    }
}


/**
* External API that checks if a version supports a specific feature. You should
* NOT directly access the `messages`.
*/
class Chat {
    private List<Message> messages;

    public Chat(List<Message> messages) {
        this.messages = messages;
    }

    public List<Message> getChatMessages(int id, int windowSize) {
        List<Message> result = new ArrayList<>();
        int idx = findIndex(id);
        if (idx == -1) {
            return result;
        }

        int start = Math.max(0, idx - windowSize);
        int end = Math.min(messages.size() - 1, idx + windowSize);

        for (int i = start; i <= end; i++) {
            result.add(messages.get(i));
        }

        return result;
    }

    private int findIndex(int id) {
        for (int i = 0; i < messages.size(); i++) {
            if (messages.get(i).id == id) {
                return i;
            }
        }
        return -1;
    }
}

class ListPointer {
    List<Message> list;
    int index;
    Message message;

    public ListPointer(List<Message> list, int index) {
        this.list = list;
        this.index = index;
        this.message = list.get(index);
    }

    public void updateMessage() {
        this.message = list.get(index);
    }
}

public class ChatMessageMerger {
    private Chat chat;
    private int windowSize;

    public ChatMessageMerger(Chat chat, int windowSize) {
        this.chat = chat;
        this.windowSize = windowSize;
    }

    public List<Message> mergeMessages(List<Integer> ids) {
        List<Message> result = new ArrayList<>();
        if (ids == null || ids.isEmpty()) {
            return result;
        }

        // Collect all message lists from each query id
        List<List<Message>> messageLists = new ArrayList<>();
        for (int id : ids) {
            List<Message> messages = chat.getChatMessages(id, windowSize);
            if (!messages.isEmpty()) {
                messageLists.add(messages);
            }
        }

        if (messageLists.isEmpty()) {
            return result;
        }

        // K-way merge: use min-heap to always extract smallest message id
        PriorityQueue<ListPointer> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a.message.id, b.message.id));

        // Initialize heap with first message from each list
        for (int i = 0; i < messageLists.size(); i++) {
            List<Message> list = messageLists.get(i);
            if (!list.isEmpty()) {
                minHeap.offer(new ListPointer(list, 0));
            }
        }

        // Track last added id to remove duplicates
        Integer lastAddedId = null;
        while (!minHeap.isEmpty()) {
            ListPointer pointer = minHeap.poll();
            Message msg = pointer.message;

            if (lastAddedId == null || msg.id != lastAddedId) {
                result.add(msg);
                lastAddedId = msg.id;
            }

            // Move to next message in this list and re-add to heap
            pointer.index = pointer.index + 1;
            if (pointer.index < pointer.list.size()) {
                pointer.updateMessage();
                minHeap.offer(pointer);
            }
        }

        return result;
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
        test5();
    }

    private static void test1() {
        System.out.println("===== Test 1 =====");
        List<Message> messages = Arrays.asList(new Message(1, "Hello"), new Message(2, "World"), new Message(3, "How"),
                new Message(4, "Are"), new Message(5, "You"), new Message(6, "Today"), new Message(7, "Friend"),
                new Message(8, "Nice"), new Message(9, "Weather"), new Message(10, "Right"));

        Chat chat = new Chat(messages);
        ChatMessageMerger merger = new ChatMessageMerger(chat, 1);
        List<Message> result = merger.mergeMessages(Arrays.asList(3, 7));
        System.out.println(result);
        // Expected: [[2: "World"], [3: "How"], [4: "Are"], [6: "Today"], [7: "Friend"],
        // [8: "Nice"]]
    }

    private static void test2() {
        System.out.println("\n===== Test 2 =====");
        List<Message> messages = new ArrayList<>();
        for (int i = 1; i <= 20; i++) {
            messages.add(new Message(i, "Msg" + i));
        }

        Chat chat = new Chat(messages);
        ChatMessageMerger merger = new ChatMessageMerger(chat, 2);
        List<Message> result = merger.mergeMessages(Arrays.asList(5, 15));
        System.out.println(result);
        // Expected: [[3: "Msg3"], [4: "Msg4"], [5: "Msg5"], [6: "Msg6"], [7: "Msg7"],
        // [13: "Msg13"], [14: "Msg14"], [15: "Msg15"], [16: "Msg16"], [17: "Msg17"]]
    }

    private static void test3() {
        System.out.println("\n===== Test 3 =====");
        List<Message> messages = new ArrayList<>();
        for (int i = 1; i <= 30; i++) {
            messages.add(new Message(i, "Message" + i));
        }

        Chat chat = new Chat(messages);
        ChatMessageMerger merger = new ChatMessageMerger(chat, 2);
        List<Message> result = merger.mergeMessages(Arrays.asList(10, 15, 20));
        System.out.println(result);
        // Expected: [[8: "Message8"], [9: "Message9"], [10: "Message10"], [11:
        // "Message11"], [12: "Message12"], [13: "Message13"], [14: "Message14"], [15:
        // "Message15"], [16: "Message16"], [17: "Message17"], [18: "Message18"], [19:
        // "Message19"], [20: "Message20"], [21: "Message21"], [22: "Message22"]]
    }

    private static void test4() {
        System.out.println("\n===== Test 4 =====");
        List<Message> messages = new ArrayList<>();
        for (int i = 1; i <= 15; i++) {
            messages.add(new Message(i, "Item" + i));
        }

        Chat chat = new Chat(messages);
        ChatMessageMerger merger = new ChatMessageMerger(chat, 2);
        List<Message> result = merger.mergeMessages(Arrays.asList(2, 13));
        System.out.println(result);
        // Expected: [[1: "Item1"], [2: "Item2"], [3: "Item3"], [4: "Item4"], [11:
        // "Item11"], [12: "Item12"], [13: "Item13"], [14: "Item14"], [15: "Item15"]]
    }

    private static void test5() {
        System.out.println("\n===== Test 5 =====");
        List<Message> messages = Arrays.asList(new Message(1, "First"), new Message(2, "Second"),
                new Message(3, "Third"), new Message(4, "Fourth"), new Message(5, "Fifth"));

        Chat chat = new Chat(messages);
        ChatMessageMerger merger = new ChatMessageMerger(chat, 1);
        List<Message> result = merger.mergeMessages(Arrays.asList(1));
        System.out.println(result);
        // Expected: [[1: "First"], [2: "Second"]]
    }
}
