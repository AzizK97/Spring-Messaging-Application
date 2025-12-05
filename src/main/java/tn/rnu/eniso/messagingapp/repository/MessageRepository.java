package tn.rnu.eniso.messagingapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.rnu.eniso.messagingapp.model.Message;

public interface MessageRepository extends JpaRepository <Message, Long> {
    List<Message> findByReceiverUsername(String receiverUserName);
}
