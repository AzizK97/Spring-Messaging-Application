package tn.rnu.eniso.messagingapp.service;

import org.springframework.stereotype.Service;

import tn.rnu.eniso.messagingapp.dal.MessageDAO;
import tn.rnu.eniso.messagingapp.model.MessageDTO;

@Service
public class ChatService {

    private final MessageDAO dao;

    public ChatService(MessageDAO dao) {
        this.dao = dao;
    }

    public void sendMessage(MessageDTO message) throws InterruptedException {
        dao.addMessage(message);
    }

    public MessageDTO receiveMessage(String receiverName) throws InterruptedException {
        return dao.removeMessage(receiverName);
    }
}
