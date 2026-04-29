package io.agora.rtc2;

import io.agora.base.internal.CalledByNative;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RecorderInfo {
    public int durationMs;
    public String fileName;
    public int fileSize;

    @CalledByNative
    public RecorderInfo(String fileName, int durationMs, int fileSize) {
        this.fileName = fileName;
        this.durationMs = durationMs;
        this.fileSize = fileSize;
    }
}
