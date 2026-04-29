package io.agora.mediaplayer.data;

import io.agora.base.internal.CalledByNative;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PlayerUpdatedInfo {
    public CacheStatistics cacheStatistics;
    private String deviceId;
    private String playerId;

    public PlayerUpdatedInfo() {
        this.playerId = null;
        this.deviceId = null;
    }

    @CalledByNative
    public PlayerUpdatedInfo(String playerId, String deviceId, CacheStatistics cacheStatistics) {
        this.playerId = playerId;
        this.deviceId = deviceId;
        this.cacheStatistics = cacheStatistics;
    }

    @CalledByNative
    public CacheStatistics getCacheStatistics() {
        return this.cacheStatistics;
    }

    @CalledByNative
    public String getDeviceId() {
        return this.deviceId;
    }

    @CalledByNative
    public String getPlayerId() {
        return this.playerId;
    }

    @CalledByNative
    public void setCacheStatistics(CacheStatistics cacheStatistics) {
        this.cacheStatistics = cacheStatistics;
    }

    @CalledByNative
    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    @CalledByNative
    public void setPlayerId(String playerId) {
        this.playerId = playerId;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("playerId=");
        sb2.append(this.playerId);
        sb2.append(" deviceId=");
        sb2.append(this.deviceId);
        if (this.cacheStatistics != null) {
            sb2.append(" cacheStatistics=");
            sb2.append(this.cacheStatistics.toString());
        }
        return sb2.toString();
    }
}
