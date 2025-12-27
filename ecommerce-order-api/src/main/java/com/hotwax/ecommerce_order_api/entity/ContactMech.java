package com.hotwax.ecommerce_order_api.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "contact_mech")
@Data
public class ContactMech {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long contactMechId;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    private String streetAddress;
    private String city;
    private String state;
    private String postalCode;
    private String phoneNumber;
    private String email;
}
