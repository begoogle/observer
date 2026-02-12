public class EmailAlert implements Observer {
    boolean is_active = true;

    public EmailAlert() {}

    public EmailAlert(boolean is_active) {
        this.is_active = is_active;
        check_status();
    }

    public void check_status() {
        if (!is_active) {
            System.out.println("EmailAlert отписан.");
        }
        else {
            System.out.println("EmailAlert добавлен.");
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
        if (cpu > 85.0 && is_active) {
            System.out.println("Email to admin@company.com: Server " + name + " CPU overload: " + cpu + "%");
        }
    }
}

