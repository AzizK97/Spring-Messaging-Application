package tn.rnu.eniso.messagingapp.service;

import org.springframework.stereotype.Service;

import tn.rnu.eniso.messagingapp.dal.MessageDAO;
import tn.rnu.eniso.messagingapp.model.Message;
import tn.rnu.eniso.messagingapp.model.MessageDTO;
import tn.rnu.eniso.messagingapp.repository.MessageRepository;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ChatService {

    private final MessageRepository messageRepository;

    public ChatService(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    public void sendMessage(MessageDTO messageDTO) throws InterruptedException {
        Message message = new Message();
        message.setSenderUsername(messageDTO.getSenderUsername());
        message.setReceiverUsername(messageDTO.getReceiverUsername());
        message.setMessageBody(messageDTO.getMessageBody());
        messageRepository.save(message);
    }

    public List<MessageDTO> receiveMessage(String receiverName) {
        List<Message> messages = messageRepository.findByReceiverUsername(receiverName);

        return messages.stream().map(msg -> {
            MessageDTO dto = new MessageDTO();
            dto.setSenderUsername(msg.getSenderUsername());
            dto.setReceiverUsername(msg.getReceiverUsername());
            dto.setMessageBody(msg.getMessageBody());
            return dto;
        }).collect(Collectors.toList());
    }
}
