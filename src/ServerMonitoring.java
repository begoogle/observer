public class ServerMonitoring implements Subject {
    private String name = "unknown";
    private double cpu;
    private double memory;
    private boolean status = true;

    private EmailAlert email_alert = new EmailAlert();
    private SMSAlert sms_alert = new SMSAlert();
    private DashboardLogger dashboard_logger = new DashboardLogger();

    public ServerMonitoring(double cpu, double memory, boolean status, String name) {
        this.cpu = cpu;
        this.memory = memory;
        this.status = status;
        this.name = name;
    }

    public void set_name(String name) { this.name = name; }

    public void set_cpu(double cpu) { this.cpu = cpu; }

    public void set_memory(double memory) { this.memory = memory; }

    public void set_status(boolean status) { this.status = status; }

    @Override
    public void registration(EmailAlert email_alert, SMSAlert sms_alert) {
        this.email_alert = email_alert;
        this.sms_alert = sms_alert;
    }

    @Override
    public void remove(EmailAlert email_alert, SMSAlert sms_alert) {
        email_alert.set_is_active(false);
        sms_alert.set_is_active(false);
    }

    @Override
    public void notification() {
        email_alert.update(cpu, memory, status, name);
        sms_alert.update(cpu, memory, status, name);
        dashboard_logger.update(cpu, memory, status, name);
    }
}
