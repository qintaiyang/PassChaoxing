package com.hyphenate.chat.adapter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMABase {
    long nativeHandler = 0;

    public native boolean _equals(EMABase eMABase);

    public native int _hashCode();

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof EMABase)) {
            return false;
        }
        EMABase eMABase = (EMABase) obj;
        return this.nativeHandler == eMABase.nativeHandler || _equals(eMABase);
    }

    public long getNativeHandler() {
        return this.nativeHandler;
    }

    public int hashCode() {
        int i_hashCode = _hashCode();
        if (i_hashCode == 0) {
            return super.hashCode();
        }
        return i_hashCode;
    }
}
