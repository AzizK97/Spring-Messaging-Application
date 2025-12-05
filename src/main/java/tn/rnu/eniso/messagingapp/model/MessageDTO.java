package tn.rnu.eniso.messagingapp.model;

public class MessageDTO {

    private String senderUserName;

    private String receiverUserName;

    private String messageBody;

    private String timeStamp;

    public String getSenderUserName() {

        return senderUserName;
    }

    public void setSenderUserName(String senderUserName) {

        this.senderUserName = senderUserName;
    }

    public String getReceiverUserName() {

        return receiverUserName;
    }

    public void setReceiverUserName(String receiverUserName) {

        this.receiverUserName = receiverUserName;
    }

    public String getMessageBody() {

        return messageBody;
    }

    public void setMessageBody(String messageBodyString) {

        this.messageBody = messageBodyString;
    }

    public String getTimeStamp() {

        return timeStamp;
    }

    public void setTimeStamp(String timeStamp) {

        this.timeStamp = timeStamp;
    }
}
