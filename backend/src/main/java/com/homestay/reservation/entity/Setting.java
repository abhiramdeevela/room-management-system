package com.homestay.reservation.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "settings")
public class Setting {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "setting_key", nullable = false, unique = true, length = 50)
    private String settingKey;

    @Column(name = "setting_value", nullable = false, columnDefinition = "TEXT")
    private String settingValue;

    @Column(nullable = false, length = 50)
    private String category; // COMPANY, BOOKING, EMAIL, THEME

    public Setting() {}

    public Setting(Long id, String settingKey, String settingValue, String category) {
        this.id = id;
        this.settingKey = settingKey;
        this.settingValue = settingValue;
        this.category = category;
    }

    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSettingKey() {
        return this.settingKey;
    }

    public void setSettingKey(String settingKey) {
        this.settingKey = settingKey;
    }

    public String getSettingValue() {
        return this.settingValue;
    }

    public void setSettingValue(String settingValue) {
        this.settingValue = settingValue;
    }

    public String getCategory() {
        return this.category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public static SettingBuilder builder() {
        return new SettingBuilder();
    }

    public static class SettingBuilder {
        private Long id;
        private String settingKey;
        private String settingValue;
        private String category;

        public SettingBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public SettingBuilder settingKey(String settingKey) {
            this.settingKey = settingKey;
            return this;
        }

        public SettingBuilder settingValue(String settingValue) {
            this.settingValue = settingValue;
            return this;
        }

        public SettingBuilder category(String category) {
            this.category = category;
            return this;
        }

        public Setting build() {
            return new Setting(this.id, this.settingKey, this.settingValue, this.category);
        }
    }

}
