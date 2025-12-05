package tn.rnu.eniso.messagingapp.dal;

import tn.rnu.eniso.messagingapp.model.MessageDTO;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import org.springframework.stereotype.Repository;

@Repository
public class MessageDAO {

    private final ConcurrentHashMap<String, LinkedBlockingQueue<MessageDTO>> queues = new ConcurrentHashMap<>();

    public boolean addMessage (MessageDTO message) throws InterruptedException {
        return queues.computeIfAbsent(message.getReceiverUserName(), q-> new LinkedBlockingQueue<>()).offer(message);
    };

    public MessageDTO removeMessage (String receiverName) throws InterruptedException {
        return queues.computeIfAbsent(receiverName, q-> new LinkedBlockingQueue<>()).poll(1, TimeUnit.HOURS);
    };
}
