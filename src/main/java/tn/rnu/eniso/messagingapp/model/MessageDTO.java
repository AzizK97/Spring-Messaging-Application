package tn.rnu.eniso.messagingapp.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MessageDTO {

    private String senderUsername;

    private String receiverUsername;

    private String messageBody;

}
