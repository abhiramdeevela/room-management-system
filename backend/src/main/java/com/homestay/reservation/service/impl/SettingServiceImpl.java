package com.homestay.reservation.service.impl;

import com.homestay.reservation.entity.Setting;
import com.homestay.reservation.exception.ResourceNotFoundException;
import com.homestay.reservation.repository.SettingRepository;
import com.homestay.reservation.service.SettingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class SettingServiceImpl implements SettingService {

    @Autowired
    private SettingRepository settingRepository;

    @Override
    public List<Setting> getAllSettings() {
        return settingRepository.findAll();
    }

    @Override
    public Map<String, String> getSettingsAsMap() {
        List<Setting> settings = settingRepository.findAll();
        Map<String, String> map = new HashMap<>();
        for (Setting setting : settings) {
            map.put(setting.getSettingKey(), setting.getSettingValue());
        }
        return map;
    }

    @Override
    public Setting getSettingByKey(String key) {
        return settingRepository.findBySettingKey(key)
                .orElseThrow(() -> new ResourceNotFoundException("Setting not found with key: " + key));
    }

    @Override
    @Transactional
    public Setting updateSetting(String key, String value) {
        Setting setting = settingRepository.findBySettingKey(key)
                .orElseThrow(() -> new ResourceNotFoundException("Setting not found with key: " + key));
        setting.setSettingValue(value);
        return settingRepository.save(setting);
    }

    @Override
    public List<Setting> getSettingsByCategory(String category) {
        return settingRepository.findByCategory(category);
    }

    @Override
    @Transactional
    public void updateSettings(Map<String, String> settingsMap) {
        for (Map.Entry<String, String> entry : settingsMap.entrySet()) {
            settingRepository.findBySettingKey(entry.getKey()).ifPresent(setting -> {
                setting.setSettingValue(entry.getValue());
                settingRepository.save(setting);
            });
        }
    }
}
