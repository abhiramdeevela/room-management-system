package com.homestay.reservation.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "check_outs")
public class CheckOut {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reservation_id", nullable = false)
    private Reservation reservation;

    @CreationTimestamp
    @Column(name = "check_out_time", updatable = false)
    private LocalDateTime checkOutTime;

    @Column(name = "damage_charges", precision = 10, scale = 2)
    private BigDecimal damageCharges = BigDecimal.ZERO;

    @Column(name = "extra_charges", precision = 10, scale = 2)
    private BigDecimal extraCharges = BigDecimal.ZERO;

    @Column(name = "total_paid", nullable = false, precision = 10, scale = 2)
    private BigDecimal totalPaid;

    @Column(columnDefinition = "TEXT")
    private String notes;

    public CheckOut() {}

    public CheckOut(Long id, Reservation reservation, LocalDateTime checkOutTime, BigDecimal damageCharges, BigDecimal extraCharges, BigDecimal totalPaid, String notes) {
        this.id = id;
        this.reservation = reservation;
        this.checkOutTime = checkOutTime;
        this.damageCharges = damageCharges;
        this.extraCharges = extraCharges;
        this.totalPaid = totalPaid;
        this.notes = notes;
    }

    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Reservation getReservation() {
        return this.reservation;
    }

    public void setReservation(Reservation reservation) {
        this.reservation = reservation;
    }

    public LocalDateTime getCheckOutTime() {
        return this.checkOutTime;
    }

    public void setCheckOutTime(LocalDateTime checkOutTime) {
        this.checkOutTime = checkOutTime;
    }

    public BigDecimal getDamageCharges() {
        return this.damageCharges;
    }

    public void setDamageCharges(BigDecimal damageCharges) {
        this.damageCharges = damageCharges;
    }

    public BigDecimal getExtraCharges() {
        return this.extraCharges;
    }

    public void setExtraCharges(BigDecimal extraCharges) {
        this.extraCharges = extraCharges;
    }

    public BigDecimal getTotalPaid() {
        return this.totalPaid;
    }

    public void setTotalPaid(BigDecimal totalPaid) {
        this.totalPaid = totalPaid;
    }

    public String getNotes() {
        return this.notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public static CheckOutBuilder builder() {
        return new CheckOutBuilder();
    }

    public static class CheckOutBuilder {
        private Long id;
        private Reservation reservation;
        private LocalDateTime checkOutTime;
        private BigDecimal damageCharges;
        private BigDecimal extraCharges;
        private BigDecimal totalPaid;
        private String notes;

        public CheckOutBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public CheckOutBuilder reservation(Reservation reservation) {
            this.reservation = reservation;
            return this;
        }

        public CheckOutBuilder checkOutTime(LocalDateTime checkOutTime) {
            this.checkOutTime = checkOutTime;
            return this;
        }

        public CheckOutBuilder damageCharges(BigDecimal damageCharges) {
            this.damageCharges = damageCharges;
            return this;
        }

        public CheckOutBuilder extraCharges(BigDecimal extraCharges) {
            this.extraCharges = extraCharges;
            return this;
        }

        public CheckOutBuilder totalPaid(BigDecimal totalPaid) {
            this.totalPaid = totalPaid;
            return this;
        }

        public CheckOutBuilder notes(String notes) {
            this.notes = notes;
            return this;
        }

        public CheckOut build() {
            return new CheckOut(this.id, this.reservation, this.checkOutTime, this.damageCharges, this.extraCharges, this.totalPaid, this.notes);
        }
    }

}
