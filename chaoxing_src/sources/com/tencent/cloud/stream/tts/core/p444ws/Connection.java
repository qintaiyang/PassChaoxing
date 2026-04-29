package com.tencent.cloud.stream.tts.core.p444ws;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface Connection {
    void close(int code, String msg);

    boolean isActive();

    void sendBinary(final byte[] data);

    void sendPing();

    void sendText(final String text);
}
