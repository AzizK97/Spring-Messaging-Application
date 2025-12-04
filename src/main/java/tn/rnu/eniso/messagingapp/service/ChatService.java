package tn.rnu.eniso.messagingapp.service;

import tn.rnu.eniso.messagingapp.dal.MessageDAO;
import tn.rnu.eniso.messagingapp.model.MessageDTO;

import java.util.concurrent.LinkedBlockingQueue;

public class ChatService extends LinkedBlockingQueue<MessageDTO> {

    private void sendMessage(MessageDTO message){

    }

    public void receiveMessage(MessageDTO message){

    }

}
