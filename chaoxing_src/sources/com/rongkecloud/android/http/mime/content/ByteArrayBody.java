package com.rongkecloud.android.http.mime.content;

import java.io.IOException;
import java.io.OutputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ByteArrayBody extends AbstractContentBody {
    private final byte[] data;
    private final String filename;

    public ByteArrayBody(byte[] bArr, String str, String str2) {
        super(str);
        if (bArr == null) {
            throw new IllegalArgumentException("byte[] may not be null");
        }
        this.data = bArr;
        this.filename = str2;
    }

    @Override // com.rongkecloud.android.http.mime.content.ContentDescriptor
    public String getCharset() {
        return null;
    }

    @Override // com.rongkecloud.android.http.mime.content.ContentDescriptor
    public long getContentLength() {
        return this.data.length;
    }

    @Override // com.rongkecloud.android.http.mime.content.ContentBody
    public String getFilename() {
        return this.filename;
    }

    @Override // com.rongkecloud.android.http.mime.content.ContentDescriptor
    public String getTransferEncoding() {
        return "binary";
    }

    @Override // com.rongkecloud.android.http.mime.content.ContentBody
    public void writeTo(OutputStream outputStream) throws IOException {
        outputStream.write(this.data);
    }

    public ByteArrayBody(byte[] bArr, String str) {
        this(bArr, "application/octet-stream", str);
    }
}
