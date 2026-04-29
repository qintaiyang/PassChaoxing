package com.tencent.cloud.stream.tts.core.p444ws;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class WebsocketProfile {
    private int connectTimeout;
    private int eventGroupThreadNum;
    private int handshakeTimeout;
    private boolean isCompression;

    public static WebsocketProfile defaultWebsocketProfile() {
        WebsocketProfile websocketProfile = new WebsocketProfile();
        websocketProfile.setCompression(false);
        websocketProfile.setHandshakeTimeout(5000);
        websocketProfile.setEventGroupThreadNum(0);
        websocketProfile.setConnectTimeout(5000);
        return websocketProfile;
    }

    public int getConnectTimeout() {
        return this.connectTimeout;
    }

    public int getEventGroupThreadNum() {
        return this.eventGroupThreadNum;
    }

    public int getHandshakeTimeout() {
        return this.handshakeTimeout;
    }

    public boolean isCompression() {
        return this.isCompression;
    }

    public void setCompression(boolean compression) {
        this.isCompression = compression;
    }

    public void setConnectTimeout(int connectTimeout) {
        this.connectTimeout = connectTimeout;
    }

    public void setEventGroupThreadNum(int eventGroupThreadNum) {
        this.eventGroupThreadNum = eventGroupThreadNum;
    }

    public void setHandshakeTimeout(int handshakeTimeout) {
        this.handshakeTimeout = handshakeTimeout;
    }
}
