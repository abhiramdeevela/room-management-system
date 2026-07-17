package com.homestay.reservation.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "amenities")
public class Amenity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String name;

    @Column(length = 255)
    private String description;

    public Amenity() {}

    public Amenity(Long id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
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

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public static AmenityBuilder builder() {
        return new AmenityBuilder();
    }

    public static class AmenityBuilder {
        private Long id;
        private String name;
        private String description;

        public AmenityBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public AmenityBuilder name(String name) {
            this.name = name;
            return this;
        }

        public AmenityBuilder description(String description) {
            this.description = description;
            return this;
        }

        public Amenity build() {
            return new Amenity(this.id, this.name, this.description);
        }
    }

}
