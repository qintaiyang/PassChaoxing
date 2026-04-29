package com.rongkecloud.android.http.mime.content;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractContentBody implements ContentBody {
    private final String mediaType;
    private final String mimeType;
    private final String subType;

    @Override // com.rongkecloud.android.http.mime.content.ContentDescriptor
    public String getMediaType() {
        return this.mediaType;
    }

    @Override // com.rongkecloud.android.http.mime.content.ContentDescriptor
    public String getMimeType() {
        return this.mimeType;
    }

    @Override // com.rongkecloud.android.http.mime.content.ContentDescriptor
    public String getSubType() {
        return this.subType;
    }

    public AbstractContentBody(String str) {
        if (str != null) {
            this.mimeType = str;
            int iIndexOf = str.indexOf(47);
            if (iIndexOf != -1) {
                this.mediaType = str.substring(0, iIndexOf);
                this.subType = str.substring(iIndexOf + 1);
                return;
            } else {
                this.mediaType = str;
                this.subType = null;
                return;
            }
        }
        throw new IllegalArgumentException("MIME type may not be null");
    }
}
