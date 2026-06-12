package org.humaneindustries;

import java.time.Instant;

public class Message {
    private Instant time;
    private String info;
    private String user;
    public Message(String message, String username){
        info = message;
        user = username;
        time = Instant.now();
    }
    public String getMsg(){
        return info;
    }
    public String getUsername(){
        return user;
    }
    public String getCompleteInfo(){
        return "User: " + user + " message:  " + info + " time: " + time;
    }
}
