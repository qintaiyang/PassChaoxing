package com.rongkecloud.android.http.mime.content;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class InputStreamBody extends AbstractContentBody {
    private final String filename;

    /* renamed from: in */
    private final InputStream f113868in;

    public InputStreamBody(InputStream inputStream, String str, String str2) {
        super(str);
        if (inputStream == null) {
            throw new IllegalArgumentException("Input stream may not be null");
        }
        this.f113868in = inputStream;
        this.filename = str2;
    }

    @Override // com.rongkecloud.android.http.mime.content.ContentDescriptor
    public String getCharset() {
        return null;
    }

    @Deprecated
    public void writeTo(OutputStream outputStream, int i11) throws IOException {
        writeTo(outputStream);
    }

    @Override // com.rongkecloud.android.http.mime.content.ContentDescriptor
    public long getContentLength() {
        return -1L;
    }

    @Override // com.rongkecloud.android.http.mime.content.ContentBody
    public String getFilename() {
        return this.filename;
    }

    public InputStream getInputStream() {
        return this.f113868in;
    }

    @Override // com.rongkecloud.android.http.mime.content.ContentDescriptor
    public String getTransferEncoding() {
        return "binary";
    }

    @Override // com.rongkecloud.android.http.mime.content.ContentBody
    public void writeTo(OutputStream outputStream) throws IOException {
        if (outputStream == null) {
            throw new IllegalArgumentException("Output stream may not be null");
        }
        try {
            byte[] bArr = new byte[4096];
            while (true) {
                int i11 = this.f113868in.read(bArr);
                if (i11 == -1) {
                    outputStream.flush();
                    this.f113868in.close();
                    return;
                }
                outputStream.write(bArr, 0, i11);
            }
        } catch (Throwable th2) {
            this.f113868in.close();
            throw th2;
        }
    }

    public InputStreamBody(InputStream inputStream, String str) {
        this(inputStream, "application/octet-stream", str);
    }
}
