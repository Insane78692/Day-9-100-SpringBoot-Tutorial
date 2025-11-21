package org.example.Loose;


public class UserServiceL {
        public NotificationService notificationService;

    public UserServiceL(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public void NotifyUser(String message){
        notificationService.send("Notification Hello ");
    }

    public void setNotificationService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public UserServiceL() {
    }
}
