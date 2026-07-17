package com.homestay.reservation.service;

import com.homestay.reservation.entity.Setting;
import java.util.List;
import java.util.Map;

public interface SettingService {
    List<Setting> getAllSettings();
    Map<String, String> getSettingsAsMap();
    Setting getSettingByKey(String key);
    Setting updateSetting(String key, String value);
    List<Setting> getSettingsByCategory(String category);
    void updateSettings(Map<String, String> settingsMap);
}
