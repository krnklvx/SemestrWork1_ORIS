package org.example.model;

public class Cake {
    // айди торта в бд PRIMARY KEY генерируется автоматически
    private Long id;
    
    private String name;
    
    private String sku;
    
    // Цена торта
    private Double price;
    
    // URL изображения торта
    private String imageUrl;

    public Cake() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
}
