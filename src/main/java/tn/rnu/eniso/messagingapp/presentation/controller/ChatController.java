package tn.rnu.eniso.messagingapp.presentation.controller;

import org.apache.logging.log4j.message.Message;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {

    @PostMapping("/chat/send")
    public void sendMessage(@RequestBody Message message) {}

    @PostMapping("chat/receive")
    public void receiveMessage(@RequestBody Message message) {}

}
