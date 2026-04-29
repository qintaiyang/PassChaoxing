package com.landicorp.uns;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CMD_GetVersionInfo {
    private static final String DEBUG_TAG = "CMD_GetVersionInfo";

    private native int native_GetVersionInfo(byte[] bArr, int i11, CMD_VersionInfo cMD_VersionInfo);

    public int GetVersionInfo(byte[] bArr, int i11, CMD_VersionInfo cMD_VersionInfo) {
        return native_GetVersionInfo(bArr, i11, cMD_VersionInfo);
    }
}
