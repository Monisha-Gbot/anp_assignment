package dao;

import model.Customer;
import java.util.List;

public interface QueueDAO {
    void addCustomer(Customer c);
    List<Customer> viewQueue();
    void serveNext();
    void cancelToken(int tokenNo);
    void servedHistory();
}

