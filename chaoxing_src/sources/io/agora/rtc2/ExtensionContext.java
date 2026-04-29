package io.agora.rtc2;

import io.agora.base.internal.CalledByNative;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ExtensionContext {
    public String extensionName;
    public boolean isValid;
    public String providerName;
    public int uid;

    @CalledByNative
    public ExtensionContext() {
        this.isValid = false;
        this.uid = 0;
        this.providerName = "";
        this.extensionName = "";
    }

    @CalledByNative
    public ExtensionContext(int uid, String providerName, String extensionName) {
        this.isValid = true;
        this.uid = uid;
        this.providerName = providerName;
        this.extensionName = extensionName;
    }
}
