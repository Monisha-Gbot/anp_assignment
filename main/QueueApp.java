package main;

import dao.QueueDAO;
import dao.QueueDAOImpl;
import model.Customer;

import java.util.Scanner;

public class QueueApp {

    public static void main(String[] args) {

        QueueDAO dao = new QueueDAOImpl();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== DIGITAL QUEUE MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Customer");
            System.out.println("2. View Queue");
            System.out.println("3. Serve Next Customer");
            System.out.println("4. Cancel Token");
            System.out.println("5. Served History");
            System.out.println("6. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    Customer c = new Customer();
                    System.out.print("Enter Customer Name: ");
                    c.setCustomerName(sc.next());
                    System.out.print("Enter Service Type: ");
                    c.setServiceType(sc.next());
                    dao.addCustomer(c);
                    break;

                case 2:
                    dao.viewQueue().forEach(q ->
                        System.out.println(
                            q.getTokenNo() + " | " +
                            q.getCustomerName() + " | " +
                            q.getServiceType()
                        )
                    );
                    break;

                case 3:
                    dao.serveNext();
                    break;

                case 4:
                    System.out.print("Enter Token No: ");
                    dao.cancelToken(sc.nextInt());
                    break;

                case 5:
                    dao.servedHistory();
                    break;

                case 6:
                    System.out.println("Exiting Application...");
                    System.exit(0);
            }
        }
    }
}
