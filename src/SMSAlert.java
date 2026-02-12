public class SMSAlert implements Observer {
    boolean is_active = true;

    public SMSAlert() {}

    public SMSAlert(boolean is_active) {
        this.is_active = is_active;
        check_status();
    }

    public void check_status() {
        if (!is_active) {
            System.out.println("SMSAlert отписан.");
        }
        else {
            System.out.println("SMSAlert добавлен.");
        }
    }

    public boolean get_is_active() {
        return is_active;
    }

    public void set_is_active(boolean is_active) {
        this.is_active = is_active;
    }

    @Override
    public void update(double cpu, double memory, boolean status, String name) {
        if (!status && is_active) {
            System.out.println("SMS to +7-999-123-45-67: Server " + name + " is DOWN!");
        }
    }
}
