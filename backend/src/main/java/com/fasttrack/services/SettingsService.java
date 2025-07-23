package com.fasttrack.services;

import com.fasttrack.models.r2objects.VersionedData;

import java.util.Map;

public interface SettingsService {
    VersionedData<Map<String,Object>> saveSettings(VersionedData<Map<String,Object>> input);
    VersionedData<Map<String,Object>> getSettings();
    Map<String,String> getSettingsPublic();
}
