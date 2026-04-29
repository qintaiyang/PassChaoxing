package io.agora.rtc2.internal;

import io.agora.base.internal.CalledByNative;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class AgoraExtension {
    private long nativeProvider;
    private String vendor;

    @CalledByNative
    public long getNativeProvider() {
        return this.nativeProvider;
    }

    @CalledByNative
    public String getVendor() {
        return this.vendor;
    }

    public AgoraExtension(String vendor, long nativeProvider) {
        this.vendor = vendor;
        this.nativeProvider = nativeProvider;
    }
}
