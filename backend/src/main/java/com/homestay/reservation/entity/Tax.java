package com.homestay.reservation.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "taxes")
public class Tax {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String name;

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal percentage;

    @Column(nullable = false)
    private Boolean active = true;

    public Tax() {}

    public Tax(Long id, String name, BigDecimal percentage, Boolean active) {
        this.id = id;
        this.name = name;
        this.percentage = percentage;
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

    public Boolean getActive() {
        return this.active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public static TaxBuilder builder() {
        return new TaxBuilder();
    }

    public static class TaxBuilder {
        private Long id;
        private String name;
        private BigDecimal percentage;
        private Boolean active;

        public TaxBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public TaxBuilder name(String name) {
            this.name = name;
            return this;
        }

        public TaxBuilder percentage(BigDecimal percentage) {
            this.percentage = percentage;
            return this;
        }

        public TaxBuilder active(Boolean active) {
            this.active = active;
            return this;
        }

        public Tax build() {
            return new Tax(this.id, this.name, this.percentage, this.active);
        }
    }

}
