public interface Subject {
    public void registration(EmailAlert email_alert, SMSAlert sms_alert);
    public void remove(EmailAlert email_alert, SMSAlert sms_alert);
    public void notification();
}
