public class NotificationService {

    public NotificationService(){
    }

    /**
     * Notifies researcher that submission was accepted
     */
    public void notifyAcceptance(){
        IO.println("\u001B[32mAccepted!\u001B[0m");
    }

    /**
     * Notifies researcher that submission was rejected
     */
    public void notifyRejection(){
        IO.println("\u001B[31mRejected!\u001B[0m");
    }

    /**
     * Notifies researcher that revision is required
     */
    public void notifyRevision(){
        IO.println("\u001B[33mRevision requested!\u001B[0m");
    }
}
