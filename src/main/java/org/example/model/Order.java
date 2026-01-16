package org.example.model;

import java.time.LocalDateTime;

public class Order {
    private Long id;
    
    private Long customerId;
    
    private Long confectionerId;
    
    private Long cakeId;
    
    private LocalDateTime orderDate;
    
    private String status;
    
    private Double totalPrice;



    private String cakeName;
    
    private String cakeImageUrl;
    
    private String confectionerName;


    public Order() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public Long getConfectionerId() {
        return confectionerId;
    }

    public void setConfectionerId(Long confectionerId) {
        this.confectionerId = confectionerId;
    }

    public Long getCakeId() {
        return cakeId;
    }

    public void setCakeId(Long cakeId) {
        this.cakeId = cakeId;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDateTime orderDate) {
        this.orderDate = orderDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(Double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public String getCakeName() {
        return cakeName;
    }

    public void setCakeName(String cakeName) {
        this.cakeName = cakeName;
    }

    public String getCakeImageUrl() {
        return cakeImageUrl;
    }

    public void setCakeImageUrl(String cakeImageUrl) {
        this.cakeImageUrl = cakeImageUrl;
    }

    public String getConfectionerName() {
        return confectionerName;
    }

    public void setConfectionerName(String confectionerName) {
        this.confectionerName = confectionerName;
    }
}
