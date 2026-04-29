package com.baidu.speech;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface EventManager {
    void registerListener(EventListener eventListener);

    void send(String str, String str2, byte[] bArr, int i11, int i12);

    void unregisterListener(EventListener eventListener);
}
