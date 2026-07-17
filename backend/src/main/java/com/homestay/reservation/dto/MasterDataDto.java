package com.homestay.reservation.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;

public class MasterDataDto {

    public static class PropertyDto {

        private Long id;

        @NotBlank(message = "Property name is required")
        private String name;

        @NotBlank(message = "Owner name is required")
        private String ownerName;

        @NotBlank(message = "Address is required")
        private String address;

        @NotBlank(message = "Contact number is required")
        private String contactNumber;

        @Email(message = "Invalid email format")
        private String email;

        private String description;
        private String location;
        private String status; // ACTIVE, INACTIVE, MAINTENANCE
        private String images;
        public PropertyDto() {}

        public PropertyDto(Long id, String name, String ownerName, String address, String contactNumber, String email, String description, String location, String status, String images) {
            this.id = id;
            this.name = name;
            this.ownerName = ownerName;
            this.address = address;
            this.contactNumber = contactNumber;
            this.email = email;
            this.description = description;
            this.location = location;
            this.status = status;
            this.images = images;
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

        public String getOwnerName() {
            return this.ownerName;
        }

        public void setOwnerName(String ownerName) {
            this.ownerName = ownerName;
        }

        public String getAddress() {
            return this.address;
        }

        public void setAddress(String address) {
            this.address = address;
        }

        public String getContactNumber() {
            return this.contactNumber;
        }

        public void setContactNumber(String contactNumber) {
            this.contactNumber = contactNumber;
        }

        public String getEmail() {
            return this.email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getDescription() {
            return this.description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public String getLocation() {
            return this.location;
        }

        public void setLocation(String location) {
            this.location = location;
        }

        public String getStatus() {
            return this.status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public String getImages() {
            return this.images;
        }

        public void setImages(String images) {
            this.images = images;
        }

        public static PropertyDtoBuilder builder() {
            return new PropertyDtoBuilder();
        }

        public static class PropertyDtoBuilder {
            private Long id;
            private String name;
            private String ownerName;
            private String address;
            private String contactNumber;
            private String email;
            private String description;
            private String location;
            private String status;
            private String images;

            public PropertyDtoBuilder id(Long id) {
                this.id = id;
                return this;
            }

            public PropertyDtoBuilder name(String name) {
                this.name = name;
                return this;
            }

            public PropertyDtoBuilder ownerName(String ownerName) {
                this.ownerName = ownerName;
                return this;
            }

            public PropertyDtoBuilder address(String address) {
                this.address = address;
                return this;
            }

            public PropertyDtoBuilder contactNumber(String contactNumber) {
                this.contactNumber = contactNumber;
                return this;
            }

            public PropertyDtoBuilder email(String email) {
                this.email = email;
                return this;
            }

            public PropertyDtoBuilder description(String description) {
                this.description = description;
                return this;
            }

            public PropertyDtoBuilder location(String location) {
                this.location = location;
                return this;
            }

            public PropertyDtoBuilder status(String status) {
                this.status = status;
                return this;
            }

            public PropertyDtoBuilder images(String images) {
                this.images = images;
                return this;
            }

            public PropertyDto build() {
                return new PropertyDto(this.id, this.name, this.ownerName, this.address, this.contactNumber, this.email, this.description, this.location, this.status, this.images);
                }
        }

    }

    public static class RoomTypeDto {

        private Long id;

        @NotBlank(message = "Name is required")
        private String name;

        @NotNull(message = "Capacity is required")
        @Min(value = 1, message = "Capacity must be at least 1")
        private Integer capacity;

        @NotNull(message = "Price is required")
        @Positive(message = "Price must be positive")
        private BigDecimal price;

        private String description;
        public RoomTypeDto() {}

        public RoomTypeDto(Long id, String name, Integer capacity, BigDecimal price, String description) {
            this.id = id;
            this.name = name;
            this.capacity = capacity;
            this.price = price;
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

        public static RoomTypeDtoBuilder builder() {
            return new RoomTypeDtoBuilder();
        }

        public static class RoomTypeDtoBuilder {
            private Long id;
            private String name;
            private Integer capacity;
            private BigDecimal price;
            private String description;

            public RoomTypeDtoBuilder id(Long id) {
                this.id = id;
                return this;
            }

            public RoomTypeDtoBuilder name(String name) {
                this.name = name;
                return this;
            }

            public RoomTypeDtoBuilder capacity(Integer capacity) {
                this.capacity = capacity;
                return this;
            }

            public RoomTypeDtoBuilder price(BigDecimal price) {
                this.price = price;
                return this;
            }

            public RoomTypeDtoBuilder description(String description) {
                this.description = description;
                return this;
            }

            public RoomTypeDto build() {
                return new RoomTypeDto(this.id, this.name, this.capacity, this.price, this.description);
                }
        }

    }

    public static class RoomDto {

        private Long id;

        @NotBlank(message = "Room number is required")
        private String roomNumber;

        @NotNull(message = "Property ID is required")
        private Long propertyId;
        private String propertyName;

        @NotNull(message = "Room Type ID is required")
        private Long roomTypeId;
        private String roomTypeName;

        @NotNull(message = "Floor is required")
        private Integer floor;

        @NotNull(message = "Capacity is required")
        private Integer capacity;

        @NotNull(message = "Price is required")
        private BigDecimal price;

        private String status; // AVAILABLE, RESERVED, OCCUPIED, CLEANING, MAINTENANCE
        private String images;
        private Set<Long> amenityIds;
        private Set<String> amenityNames;
        public RoomDto() {}

        public RoomDto(Long id, String roomNumber, Long propertyId, String propertyName, Long roomTypeId, String roomTypeName, Integer floor, Integer capacity, BigDecimal price, String status, String images, Set<Long> amenityIds, Set<String> amenityNames) {
            this.id = id;
            this.roomNumber = roomNumber;
            this.propertyId = propertyId;
            this.propertyName = propertyName;
            this.roomTypeId = roomTypeId;
            this.roomTypeName = roomTypeName;
            this.floor = floor;
            this.capacity = capacity;
            this.price = price;
            this.status = status;
            this.images = images;
            this.amenityIds = amenityIds;
            this.amenityNames = amenityNames;
        }

        public Long getId() {
            return this.id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getRoomNumber() {
            return this.roomNumber;
        }

        public void setRoomNumber(String roomNumber) {
            this.roomNumber = roomNumber;
        }

        public Long getPropertyId() {
            return this.propertyId;
        }

        public void setPropertyId(Long propertyId) {
            this.propertyId = propertyId;
        }

        public String getPropertyName() {
            return this.propertyName;
        }

        public void setPropertyName(String propertyName) {
            this.propertyName = propertyName;
        }

        public Long getRoomTypeId() {
            return this.roomTypeId;
        }

        public void setRoomTypeId(Long roomTypeId) {
            this.roomTypeId = roomTypeId;
        }

        public String getRoomTypeName() {
            return this.roomTypeName;
        }

        public void setRoomTypeName(String roomTypeName) {
            this.roomTypeName = roomTypeName;
        }

        public Integer getFloor() {
            return this.floor;
        }

        public void setFloor(Integer floor) {
            this.floor = floor;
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

        public String getStatus() {
            return this.status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public String getImages() {
            return this.images;
        }

        public void setImages(String images) {
            this.images = images;
        }

        public Set<Long> getAmenityIds() {
            return this.amenityIds;
        }

        public void setAmenityIds(Set<Long> amenityIds) {
            this.amenityIds = amenityIds;
        }

        public Set<String> getAmenityNames() {
            return this.amenityNames;
        }

        public void setAmenityNames(Set<String> amenityNames) {
            this.amenityNames = amenityNames;
        }

        public static RoomDtoBuilder builder() {
            return new RoomDtoBuilder();
        }

        public static class RoomDtoBuilder {
            private Long id;
            private String roomNumber;
            private Long propertyId;
            private String propertyName;
            private Long roomTypeId;
            private String roomTypeName;
            private Integer floor;
            private Integer capacity;
            private BigDecimal price;
            private String status;
            private String images;
            private Set<Long> amenityIds;
            private Set<String> amenityNames;

            public RoomDtoBuilder id(Long id) {
                this.id = id;
                return this;
            }

            public RoomDtoBuilder roomNumber(String roomNumber) {
                this.roomNumber = roomNumber;
                return this;
            }

            public RoomDtoBuilder propertyId(Long propertyId) {
                this.propertyId = propertyId;
                return this;
            }

            public RoomDtoBuilder propertyName(String propertyName) {
                this.propertyName = propertyName;
                return this;
            }

            public RoomDtoBuilder roomTypeId(Long roomTypeId) {
                this.roomTypeId = roomTypeId;
                return this;
            }

            public RoomDtoBuilder roomTypeName(String roomTypeName) {
                this.roomTypeName = roomTypeName;
                return this;
            }

            public RoomDtoBuilder floor(Integer floor) {
                this.floor = floor;
                return this;
            }

            public RoomDtoBuilder capacity(Integer capacity) {
                this.capacity = capacity;
                return this;
            }

            public RoomDtoBuilder price(BigDecimal price) {
                this.price = price;
                return this;
            }

            public RoomDtoBuilder status(String status) {
                this.status = status;
                return this;
            }

            public RoomDtoBuilder images(String images) {
                this.images = images;
                return this;
            }

            public RoomDtoBuilder amenityIds(Set<Long> amenityIds) {
                this.amenityIds = amenityIds;
                return this;
            }

            public RoomDtoBuilder amenityNames(Set<String> amenityNames) {
                this.amenityNames = amenityNames;
                return this;
            }

            public RoomDto build() {
                return new RoomDto(this.id, this.roomNumber, this.propertyId, this.propertyName, this.roomTypeId, this.roomTypeName, this.floor, this.capacity, this.price, this.status, this.images, this.amenityIds, this.amenityNames);
                }
        }

    }

    public static class AmenityDto {

        private Long id;

        @NotBlank(message = "Amenity name is required")
        private String name;

        private String description;
        public AmenityDto() {}

        public AmenityDto(Long id, String name, String description) {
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

        public static AmenityDtoBuilder builder() {
            return new AmenityDtoBuilder();
        }

        public static class AmenityDtoBuilder {
            private Long id;
            private String name;
            private String description;

            public AmenityDtoBuilder id(Long id) {
                this.id = id;
                return this;
            }

            public AmenityDtoBuilder name(String name) {
                this.name = name;
                return this;
            }

            public AmenityDtoBuilder description(String description) {
                this.description = description;
                return this;
            }

            public AmenityDto build() {
                return new AmenityDto(this.id, this.name, this.description);
                }
        }

    }

    public static class TaxDto {

        private Long id;
        @NotBlank(message = "Tax name is required")
        private String name;
        @NotNull(message = "Percentage is required")
        private BigDecimal percentage;
        private Boolean active;
        public TaxDto() {}

        public TaxDto(Long id, String name, BigDecimal percentage, Boolean active) {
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

        public static TaxDtoBuilder builder() {
            return new TaxDtoBuilder();
        }

        public static class TaxDtoBuilder {
            private Long id;
            private String name;
            private BigDecimal percentage;
            private Boolean active;

            public TaxDtoBuilder id(Long id) {
                this.id = id;
                return this;
            }

            public TaxDtoBuilder name(String name) {
                this.name = name;
                return this;
            }

            public TaxDtoBuilder percentage(BigDecimal percentage) {
                this.percentage = percentage;
                return this;
            }

            public TaxDtoBuilder active(Boolean active) {
                this.active = active;
                return this;
            }

            public TaxDto build() {
                return new TaxDto(this.id, this.name, this.percentage, this.active);
                }
        }

    }

    public static class DiscountDto {

        private Long id;
        @NotBlank(message = "Discount name is required")
        private String name;
        private BigDecimal percentage;
        private BigDecimal amount;
        private Boolean active;
        public DiscountDto() {}

        public DiscountDto(Long id, String name, BigDecimal percentage, BigDecimal amount, Boolean active) {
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

        public static DiscountDtoBuilder builder() {
            return new DiscountDtoBuilder();
        }

        public static class DiscountDtoBuilder {
            private Long id;
            private String name;
            private BigDecimal percentage;
            private BigDecimal amount;
            private Boolean active;

            public DiscountDtoBuilder id(Long id) {
                this.id = id;
                return this;
            }

            public DiscountDtoBuilder name(String name) {
                this.name = name;
                return this;
            }

            public DiscountDtoBuilder percentage(BigDecimal percentage) {
                this.percentage = percentage;
                return this;
            }

            public DiscountDtoBuilder amount(BigDecimal amount) {
                this.amount = amount;
                return this;
            }

            public DiscountDtoBuilder active(Boolean active) {
                this.active = active;
                return this;
            }

            public DiscountDto build() {
                return new DiscountDto(this.id, this.name, this.percentage, this.amount, this.active);
                }
        }

    }

    public static class CouponDto {

        private Long id;
        @NotBlank(message = "Coupon code is required")
        private String code;
        private BigDecimal percentage;
        private BigDecimal amount;
        private Boolean active;
        @NotNull(message = "Expiry date is required")
        private LocalDate expiryDate;
        public CouponDto() {}

        public CouponDto(Long id, String code, BigDecimal percentage, BigDecimal amount, Boolean active, LocalDate expiryDate) {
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

        public static CouponDtoBuilder builder() {
            return new CouponDtoBuilder();
        }

        public static class CouponDtoBuilder {
            private Long id;
            private String code;
            private BigDecimal percentage;
            private BigDecimal amount;
            private Boolean active;
            private LocalDate expiryDate;

            public CouponDtoBuilder id(Long id) {
                this.id = id;
                return this;
            }

            public CouponDtoBuilder code(String code) {
                this.code = code;
                return this;
            }

            public CouponDtoBuilder percentage(BigDecimal percentage) {
                this.percentage = percentage;
                return this;
            }

            public CouponDtoBuilder amount(BigDecimal amount) {
                this.amount = amount;
                return this;
            }

            public CouponDtoBuilder active(Boolean active) {
                this.active = active;
                return this;
            }

            public CouponDtoBuilder expiryDate(LocalDate expiryDate) {
                this.expiryDate = expiryDate;
                return this;
            }

            public CouponDto build() {
                return new CouponDto(this.id, this.code, this.percentage, this.amount, this.active, this.expiryDate);
                }
        }

    }
}
