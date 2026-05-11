public class NotificationService {

    public NotificationService(){
    }

    public void notifyAcceptance(){
        IO.println("\u001B[32mAccepted!\u001B[0m");
    }

    public void notifyRejection(){
        IO.println("\u001B[31mRejected!\u001B[0m");
    }

    public void notifyRevision(){
        IO.println("\u001B[33mRevision requested!\u001B[0m");
    }
}
