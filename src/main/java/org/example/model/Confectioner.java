package org.example.model;

 // Confectioner : Cake: M:M через таблицу confectioner_cake
 // Confectioner : Order: 1:M через таблицу orders (один кондитер → много заказов)
 // Confectioner : Customer: M:M опосредованно через таблицу orders (один кондитер может получать заказы от разных заказчиков)

public class Confectioner {
    private Long id;

    private String name;
    
    private String description;
    
    private String phone;
    
    private String imageUrl;

    private Double rating;

    public Confectioner() {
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }
}
