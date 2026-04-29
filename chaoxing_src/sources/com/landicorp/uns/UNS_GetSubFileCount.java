package com.landicorp.uns;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class UNS_GetSubFileCount {
    private static final String DEBUG_TAG = "UNS_GetSubFileCount";

    private native int native_GetSubFileCount(byte[] bArr, int i11);

    public int GetSubFileCount(byte[] bArr, int i11) {
        return native_GetSubFileCount(bArr, i11);
    }
}
