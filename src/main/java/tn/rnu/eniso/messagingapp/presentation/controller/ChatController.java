package tn.rnu.eniso.messagingapp.presentation.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.rnu.eniso.messagingapp.model.MessageDTO;
import tn.rnu.eniso.messagingapp.service.ChatService;

@RestController
@RequestMapping("/chat")
public class ChatController {

    ChatService chatService;

    public ChatController(ChatService chatService){
        this.chatService = chatService;
    }

    @PostMapping("/send")
    public void sendMessage(@RequestBody MessageDTO message) throws InterruptedException {
        chatService.sendMessage(message);
    }

    @PostMapping("/receive")
    public MessageDTO receiveMessage(@RequestBody MessageDTO message) throws InterruptedException {
        return chatService.receiveMessage(message.getReceiverUserName());
    }
}
