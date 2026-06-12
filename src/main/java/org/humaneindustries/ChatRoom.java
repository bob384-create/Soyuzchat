package org.humaneindustries;
import java.time.Instant;
import java.util.ArrayList;

public class ChatRoom {
    private int id;
    private String name;
    private ArrayList<Message> messages = new ArrayList<>();
    public ChatRoom(int ids, String nametb) {
        id = ids;
        name = nametb;
    }
    public int getId(){
        return id;
    }
    public String getName() {
        return name;
    }
    public void sendMsg(String user, String message){
        messages.add(new Message(user, message));
        System.out.println("User " + user + " attempt to sent message: " + message + " time: " + Instant.now());
    }
    public ArrayList<Message> getMessages(){
        return messages;
    }
}
