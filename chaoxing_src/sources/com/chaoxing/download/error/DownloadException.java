package com.chaoxing.download.error;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class DownloadException extends Exception {
    private static final long serialVersionUID = 1;
    private String mExtra;

    public DownloadException(String message) {
        super(message);
    }

    public DownloadException(String message, String extra) {
        super(message);
        this.mExtra = extra;
    }

    public String getExtra() {
        return this.mExtra;
    }
}
