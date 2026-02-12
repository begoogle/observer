public class DashboardLogger implements Observer {
    @Override
    public void update(double cpu, double memory, boolean status, String name) {
        System.out.print("Name: " + name + " memory: " + memory + " status: ");
        if (status) {
            System.out.println("ACTIVE");
        }
        else {
            System.out.println("OFFLINE");
        }
    }
}
