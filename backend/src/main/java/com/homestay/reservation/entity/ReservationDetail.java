package com.homestay.reservation.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "reservation_details")
public class ReservationDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reservation_id", nullable = false)
    @JsonIgnore
    private Reservation reservation;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "room_id", nullable = false)
    private Room room;

    @Column(nullable = false)
    private Integer adults;

    @Column(nullable = false)
    private Integer children = 0;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price; // Base price for the room stay

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal discount = BigDecimal.ZERO;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal tax = BigDecimal.ZERO;

    @Column(name = "total_amount", nullable = false, precision = 10, scale = 2)
    private BigDecimal totalAmount;

    public ReservationDetail() {}

    public ReservationDetail(Long id, Reservation reservation, Room room, Integer adults, Integer children, BigDecimal price, BigDecimal discount, BigDecimal tax, BigDecimal totalAmount) {
        this.id = id;
        this.reservation = reservation;
        this.room = room;
        this.adults = adults;
        this.children = children;
        this.price = price;
        this.discount = discount;
        this.tax = tax;
        this.totalAmount = totalAmount;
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

    public Room getRoom() {
        return this.room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    public Integer getAdults() {
        return this.adults;
    }

    public void setAdults(Integer adults) {
        this.adults = adults;
    }

    public Integer getChildren() {
        return this.children;
    }

    public void setChildren(Integer children) {
        this.children = children;
    }

    public BigDecimal getPrice() {
        return this.price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public BigDecimal getDiscount() {
        return this.discount;
    }

    public void setDiscount(BigDecimal discount) {
        this.discount = discount;
    }

    public BigDecimal getTax() {
        return this.tax;
    }

    public void setTax(BigDecimal tax) {
        this.tax = tax;
    }

    public BigDecimal getTotalAmount() {
        return this.totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public static ReservationDetailBuilder builder() {
        return new ReservationDetailBuilder();
    }

    public static class ReservationDetailBuilder {
        private Long id;
        private Reservation reservation;
        private Room room;
        private Integer adults;
        private Integer children;
        private BigDecimal price;
        private BigDecimal discount;
        private BigDecimal tax;
        private BigDecimal totalAmount;

        public ReservationDetailBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public ReservationDetailBuilder reservation(Reservation reservation) {
            this.reservation = reservation;
            return this;
        }

        public ReservationDetailBuilder room(Room room) {
            this.room = room;
            return this;
        }

        public ReservationDetailBuilder adults(Integer adults) {
            this.adults = adults;
            return this;
        }

        public ReservationDetailBuilder children(Integer children) {
            this.children = children;
            return this;
        }

        public ReservationDetailBuilder price(BigDecimal price) {
            this.price = price;
            return this;
        }

        public ReservationDetailBuilder discount(BigDecimal discount) {
            this.discount = discount;
            return this;
        }

        public ReservationDetailBuilder tax(BigDecimal tax) {
            this.tax = tax;
            return this;
        }

        public ReservationDetailBuilder totalAmount(BigDecimal totalAmount) {
            this.totalAmount = totalAmount;
            return this;
        }

        public ReservationDetail build() {
            return new ReservationDetail(this.id, this.reservation, this.room, this.adults, this.children, this.price, this.discount, this.tax, this.totalAmount);
        }
    }

}
