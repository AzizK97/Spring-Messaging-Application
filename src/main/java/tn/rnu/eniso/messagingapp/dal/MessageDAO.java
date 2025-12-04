package tn.rnu.eniso.messagingapp.dal;

public interface MessageDAO {

    public void createMessage (Object message);

    public void deleteMessage (Object message);

    public void readMessage (Object message);

    public void updateMessage (Object message);

}
