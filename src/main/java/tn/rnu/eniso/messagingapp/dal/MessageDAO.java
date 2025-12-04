package tn.rnu.eniso.messagingapp.dal;

public interface MessageDAO {

    public void send (int id, int receiverId, int senderId, String body);

    public void receive (int id, int receiverId, int senderId, String body);

}
