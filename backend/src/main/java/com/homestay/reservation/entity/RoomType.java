package com.homestay.reservation.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "room_types")
public class RoomType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String name; // Standard, Deluxe, Family, Suite

    @Column(nullable = false)
    private Integer capacity;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(columnDefinition = "TEXT")
    private String description;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public RoomType() {}

    public RoomType(Long id, String name, Integer capacity, BigDecimal price, String description, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.name = name;
        this.capacity = capacity;
        this.price = price;
        this.description = description;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getCapacity() {
        return this.capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public BigDecimal getPrice() {
        return this.price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getCreatedAt() {
        return this.createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return this.updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public static RoomTypeBuilder builder() {
        return new RoomTypeBuilder();
    }

    public static class RoomTypeBuilder {
        private Long id;
        private String name;
        private Integer capacity;
        private BigDecimal price;
        private String description;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public RoomTypeBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public RoomTypeBuilder name(String name) {
            this.name = name;
            return this;
        }

        public RoomTypeBuilder capacity(Integer capacity) {
            this.capacity = capacity;
            return this;
        }

        public RoomTypeBuilder price(BigDecimal price) {
            this.price = price;
            return this;
        }

        public RoomTypeBuilder description(String description) {
            this.description = description;
            return this;
        }

        public RoomTypeBuilder createdAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public RoomTypeBuilder updatedAt(LocalDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        public RoomType build() {
            return new RoomType(this.id, this.name, this.capacity, this.price, this.description, this.createdAt, this.updatedAt);
        }
    }

}
