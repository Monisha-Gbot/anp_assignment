package dao;

import model.Customer;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class QueueDAOImpl implements QueueDAO {

    Connection con = DBConnection.getConnection();

    @Override
    public void addCustomer(Customer c) {
        try {
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO `queue` (customer_name, service_type, status) VALUES (?, ?, ?)"
            );
            ps.setString(1, c.getCustomerName());
            ps.setString(2, c.getServiceType());
            ps.setString(3, "WAITING");
            ps.executeUpdate();
            System.out.println("Token Generated Successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Customer> viewQueue() {
        List<Customer> list = new ArrayList<>();
        try {
            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM `queue` WHERE status='WAITING'"
            );
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Customer c = new Customer();
                c.setTokenNo(rs.getInt("token_no"));
                c.setCustomerName(rs.getString("customer_name"));
                c.setServiceType(rs.getString("service_type"));
                c.setStatus(rs.getString("status"));
                list.add(c);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public void serveNext() {
        try {
            PreparedStatement ps = con.prepareStatement(
                "SELECT token_no FROM `queue` WHERE status='WAITING' ORDER BY token_no LIMIT 1"
            );
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int token = rs.getInt(1);
                PreparedStatement update = con.prepareStatement(
                    "UPDATE `queue` SET status='SERVED' WHERE token_no=?"
                );
                update.setInt(1, token);
                update.executeUpdate();
                System.out.println("Serving Token No: " + token);
            } else {
                System.out.println("No customers in queue");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void cancelToken(int tokenNo) {
        try {
            PreparedStatement ps = con.prepareStatement(
                "UPDATE `queue` SET status='CANCELLED' WHERE token_no=?"
            );
            ps.setInt(1, tokenNo);
            ps.executeUpdate();
            System.out.println("Token Cancelled");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void servedHistory() {
        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(
                "SELECT * FROM `queue` WHERE status='SERVED'"
            );
            System.out.println("\nServed Customers:");
            while (rs.next()) {
                System.out.println(
                    rs.getInt("token_no") + " " +
                    rs.getString("customer_name")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
