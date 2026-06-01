package com.example.demoStep3.controller;

import com.example.demoStep3.dto.CustomerViewDto;
import com.example.demoStep3.domain.Customer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.sql.DataSource;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    @Autowired
    private DataSource dataSource;

    @GetMapping("/all")
    public List<Customer> getCustomersFromMySQL() {

        List<Customer> customers =
                new ArrayList<>();

        String sql =
                "SELECT custid, name, address, phone FROM Customer";

        try {

            Connection conn =
                    dataSource.getConnection();

            PreparedStatement stmt =
                    conn.prepareStatement(sql);

            ResultSet rs =
                    stmt.executeQuery();

            while (rs.next()) {

                Customer c = new Customer(

                        rs.getInt("custid"),
                        rs.getString("name"),
                        rs.getString("address"),
                        rs.getString("phone")
                );

                customers.add(c);
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return customers;
    }

    @GetMapping
    public List<CustomerViewDto> getCustomersWithViewDto() {

        List<CustomerViewDto> result =
                new ArrayList<>();

        String sql =
                "SELECT custid, name, address FROM Customer";

        try {

            Connection conn =
                    dataSource.getConnection();

            PreparedStatement stmt =
                    conn.prepareStatement(sql);

            ResultSet rs =
                    stmt.executeQuery();

            while (rs.next()) {

                result.add(

                        new CustomerViewDto(

                                rs.getInt("custid"),
                                rs.getString("name"),
                                rs.getString("address")
                        )
                );
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return result;
    }
}