package com.homestay.reservation.controller;

import com.homestay.reservation.entity.Setting;
import com.homestay.reservation.service.SettingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/settings")
public class SettingController {

    @Autowired
    private SettingService settingService;

    @GetMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'MANAGER', 'RECEPTIONIST')")
    public ResponseEntity<Map<String, String>> getSettings() {
        return ResponseEntity.ok(settingService.getSettingsAsMap());
    }

    @GetMapping("/raw")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    public ResponseEntity<List<Setting>> getRawSettings() {
        return ResponseEntity.ok(settingService.getAllSettings());
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    public ResponseEntity<String> updateSettings(@RequestBody Map<String, String> settingsMap) {
        settingService.updateSettings(settingsMap);
        return ResponseEntity.ok("Settings updated successfully");
    }

    @PutMapping("/{key}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    public ResponseEntity<Setting> updateSettingSingle(@PathVariable String key, @RequestParam String value) {
        return ResponseEntity.ok(settingService.updateSetting(key, value));
    }
}
