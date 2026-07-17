package com.homestay.reservation.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "coupons")
public class Coupon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String code;

    @Column(precision = 5, scale = 2)
    private BigDecimal percentage;

    @Column(precision = 10, scale = 2)
    private BigDecimal amount;

    @Column(nullable = false)
    private Boolean active = true;

    @Column(name = "expiry_date", nullable = false)
    private LocalDate expiryDate;

    public Coupon() {}

    public Coupon(Long id, String code, BigDecimal percentage, BigDecimal amount, Boolean active, LocalDate expiryDate) {
        this.id = id;
        this.code = code;
        this.percentage = percentage;
        this.amount = amount;
        this.active = active;
        this.expiryDate = expiryDate;
    }

    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return this.code;
    }

    public void setCode(String code) {
        this.code = code;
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

    public LocalDate getExpiryDate() {
        return this.expiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    public static CouponBuilder builder() {
        return new CouponBuilder();
    }

    public static class CouponBuilder {
        private Long id;
        private String code;
        private BigDecimal percentage;
        private BigDecimal amount;
        private Boolean active;
        private LocalDate expiryDate;

        public CouponBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public CouponBuilder code(String code) {
            this.code = code;
            return this;
        }

        public CouponBuilder percentage(BigDecimal percentage) {
            this.percentage = percentage;
            return this;
        }

        public CouponBuilder amount(BigDecimal amount) {
            this.amount = amount;
            return this;
        }

        public CouponBuilder active(Boolean active) {
            this.active = active;
            return this;
        }

        public CouponBuilder expiryDate(LocalDate expiryDate) {
            this.expiryDate = expiryDate;
            return this;
        }

        public Coupon build() {
            return new Coupon(this.id, this.code, this.percentage, this.amount, this.active, this.expiryDate);
        }
    }

}
