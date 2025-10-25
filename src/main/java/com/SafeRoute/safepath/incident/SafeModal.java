package com.SafeRoute.safepath.incident;


import com.SafeRoute.safepath.user.User;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.Instant;

@Entity
@Table(name = "incidents")

public class SafeModal {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; ;
    @NotNull(message = "type cannot be empty")
    private String type;
    @NotNull(message  ="Description cannot be empty")
    @Size(max= 500,message = "Description can be of max 500 words")
    private String description;
    @NotNull(message = "lat cannot be empty" )
    @DecimalMin( value ="-90", message ="Latitude must be >=90")
    @DecimalMax(value = "90",message = "Latitude must be <=90")
    private Double lat;
     @NotNull(message = "Longitude cant be empty")
     @DecimalMin(value= "-180",message = "Longitude must be >=-180")
     @DecimalMax(value="180", message="Longitude must be <=180")
    private Double lng;
    Instant createdAt = Instant.now();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    @JsonIgnore
    private User user;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

   public String getDescription() {
        return this.description;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    public Double getLat() {
        return lat;
    }

    public void setLat(Double lat) {
        this.lat = lat;
    }

    public Double getLng() {
        return lng;
    }

    public void setLng(Double lng) {
        this.lng = lng;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
