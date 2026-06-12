package org.humaneindustries;


public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to Humane Industries");
        ChatRoom chat = new ChatRoom(1, "Main Chat");
        String user1 = "Admin";
        String user2 = "test1";
        String user3 = "test2";
        String user4 = "test3";
        chat.sendMsg(user1, "testing for admin");
        chat.sendMsg(user2, "testing for user1");
        chat.sendMsg(user3, "testing for user2");
        chat.sendMsg(user4, "testing for user3");
    }
}