package PatronBridge;

public class SMS implements MedioNotif{

    @Override
    public String enviarNotif() {
        return "SMS";
    }
}
