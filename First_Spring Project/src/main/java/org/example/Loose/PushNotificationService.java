package org.example.Loose;

public class PushNotificationService implements NotificationService {
    @Override
    public void send(String message){
        // PUSH
        System.out.println("SMS : " + message);
    }
}
