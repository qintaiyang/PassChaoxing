package com.landicorp.uns;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class UNS_GetEntireFileHeader {
    private static final String DEBUG_TAG = "UNS_GetEntireFileHeader";

    private native int native_GetEntireFileHeader(byte[] bArr, int i11, UNS_EntireFileInfo uNS_EntireFileInfo);

    public int GetEntireFileHeader(byte[] bArr, int i11, UNS_EntireFileInfo uNS_EntireFileInfo) {
        return native_GetEntireFileHeader(bArr, i11, uNS_EntireFileInfo);
    }
}
