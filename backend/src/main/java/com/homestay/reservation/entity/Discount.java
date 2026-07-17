package com.homestay.reservation.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "discounts")
public class Discount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String name;

    @Column(precision = 5, scale = 2)
    private BigDecimal percentage; // e.g., 10.00 for 10%

    @Column(precision = 10, scale = 2)
    private BigDecimal amount; // Flat discount amount (e.g., $15.00)

    @Column(nullable = false)
    private Boolean active = true;

    public Discount() {}

    public Discount(Long id, String name, BigDecimal percentage, BigDecimal amount, Boolean active) {
        this.id = id;
        this.name = name;
        this.percentage = percentage;
        this.amount = amount;
        this.active = active;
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

    public BigDecimal getPercentage() {
        return this.percentage;
    }

    public void setPercentage(BigDecimal percentage) {
        this.percentage = percentage;
    }

    public BigDecimal getAmount() {
        return this.amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public Boolean getActive() {
        return this.active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public static DiscountBuilder builder() {
        return new DiscountBuilder();
    }

    public static class DiscountBuilder {
        private Long id;
        private String name;
        private BigDecimal percentage;
        private BigDecimal amount;
        private Boolean active;

        public DiscountBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public DiscountBuilder name(String name) {
            this.name = name;
            return this;
        }

        public DiscountBuilder percentage(BigDecimal percentage) {
            this.percentage = percentage;
            return this;
        }

        public DiscountBuilder amount(BigDecimal amount) {
            this.amount = amount;
            return this;
        }

        public DiscountBuilder active(Boolean active) {
            this.active = active;
            return this;
        }

        public Discount build() {
            return new Discount(this.id, this.name, this.percentage, this.amount, this.active);
        }
    }

}
