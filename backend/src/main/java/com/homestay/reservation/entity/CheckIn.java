package com.homestay.reservation.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "check_ins")
public class CheckIn {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reservation_id", nullable = false)
    private Reservation reservation;

    @CreationTimestamp
    @Column(name = "check_in_time", updatable = false)
    private LocalDateTime checkInTime;

    @Column(name = "document_uploaded", columnDefinition = "TEXT")
    private String documentUploaded; // File path/URL of uploaded ID

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assigned_room_id", nullable = false)
    private Room assignedRoom;

    @Column(columnDefinition = "TEXT")
    private String notes;

    public CheckIn() {}

    public CheckIn(Long id, Reservation reservation, LocalDateTime checkInTime, String documentUploaded, Room assignedRoom, String notes) {
        this.id = id;
        this.reservation = reservation;
        this.checkInTime = checkInTime;
        this.documentUploaded = documentUploaded;
        this.assignedRoom = assignedRoom;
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

    public LocalDateTime getCheckInTime() {
        return this.checkInTime;
    }

    public void setCheckInTime(LocalDateTime checkInTime) {
        this.checkInTime = checkInTime;
    }

    public String getDocumentUploaded() {
        return this.documentUploaded;
    }

    public void setDocumentUploaded(String documentUploaded) {
        this.documentUploaded = documentUploaded;
    }

    public Room getAssignedRoom() {
        return this.assignedRoom;
    }

    public void setAssignedRoom(Room assignedRoom) {
        this.assignedRoom = assignedRoom;
    }

    public String getNotes() {
        return this.notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public static CheckInBuilder builder() {
        return new CheckInBuilder();
    }

    public static class CheckInBuilder {
        private Long id;
        private Reservation reservation;
        private LocalDateTime checkInTime;
        private String documentUploaded;
        private Room assignedRoom;
        private String notes;

        public CheckInBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public CheckInBuilder reservation(Reservation reservation) {
            this.reservation = reservation;
            return this;
        }

        public CheckInBuilder checkInTime(LocalDateTime checkInTime) {
            this.checkInTime = checkInTime;
            return this;
        }

        public CheckInBuilder documentUploaded(String documentUploaded) {
            this.documentUploaded = documentUploaded;
            return this;
        }

        public CheckInBuilder assignedRoom(Room assignedRoom) {
            this.assignedRoom = assignedRoom;
            return this;
        }

        public CheckInBuilder notes(String notes) {
            this.notes = notes;
            return this;
        }

        public CheckIn build() {
            return new CheckIn(this.id, this.reservation, this.checkInTime, this.documentUploaded, this.assignedRoom, this.notes);
        }
    }

}
