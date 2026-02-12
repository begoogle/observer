public class Main {
    public static void main() {
        ServerMonitoring server_monitoring = new ServerMonitoring(95.0, 45.0, true, "web-server-01");
        EmailAlert emailAlert = new EmailAlert(true);
        SMSAlert smsAlert = new SMSAlert(true);
        server_monitoring.registration(emailAlert, smsAlert);

        server_monitoring.notification();

        server_monitoring.set_status(false);

        emailAlert.set_is_active(false);

        emailAlert.check_status();

        server_monitoring.notification();


    }
}
