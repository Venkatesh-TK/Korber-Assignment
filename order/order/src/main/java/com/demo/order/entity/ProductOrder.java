package com.demo.order.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Data
@Table(name = "product_order")
public class ProductOrder implements Serializable {

    @Serial
    private static final long serialVersionUID = -413451267876334565L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name= "order_id")
    private Long orderId;

    @Column(name= "product_id")
    private Long productId;

    @Column(name= "product_name")
    private String productName;

    @Column(name= "quantity")
    private Integer quantity;

    @Column(name= "status")
    private String status;

    @Column(name= "order_date")
    private LocalDate orderDate;
}
