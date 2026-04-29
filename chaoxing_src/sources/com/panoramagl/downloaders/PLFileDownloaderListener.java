package com.panoramagl.downloaders;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface PLFileDownloaderListener {
    void didBeginDownload(String str, long j11);

    void didEndDownload(String str, byte[] bArr, long j11);

    void didErrorDownload(String str, String str2, int i11, byte[] bArr);

    void didProgressDownload(String str, int i11);

    void didStopDownload(String str);
}
