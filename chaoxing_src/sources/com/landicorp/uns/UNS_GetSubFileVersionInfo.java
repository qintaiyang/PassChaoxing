package com.landicorp.uns;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class UNS_GetSubFileVersionInfo {
    private static final String DEBUG_TAG = "UNS_GetSubFileVersionInfo";

    private native int native_GetSubFileVersionInfo1(byte[] bArr, int i11, int i12, FILE_VersionInfo fILE_VersionInfo);

    private native int native_GetSubFileVersionInfo2(byte[] bArr, int i11, FILE_VersionInfo fILE_VersionInfo);

    public int GetSubFileVersionInfo(byte[] bArr, int i11, int i12, FILE_VersionInfo fILE_VersionInfo) {
        return native_GetSubFileVersionInfo1(bArr, i11, i12, fILE_VersionInfo);
    }

    public int GetSubFileVersionInfo(byte[] bArr, int i11, FILE_VersionInfo fILE_VersionInfo) {
        return native_GetSubFileVersionInfo2(bArr, i11, fILE_VersionInfo);
    }
}
