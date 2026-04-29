package org.apache.commons.httpclient.methods;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class InputStreamRequestEntity implements RequestEntity {
    public static final int CONTENT_LENGTH_AUTO = -2;
    private static final Log LOG;

    /* renamed from: class$org$apache$commons$httpclient$methods$InputStreamRequestEntity */
    static /* synthetic */ Class f141277x1e8ad3e5;
    private byte[] buffer;
    private InputStream content;
    private long contentLength;
    private String contentType;

    public InputStreamRequestEntity(InputStream inputStream) {
        this(inputStream, (String) null);
    }

    static {
        Class clsClass$ = f141277x1e8ad3e5;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.commons.httpclient.methods.InputStreamRequestEntity");
            f141277x1e8ad3e5 = clsClass$;
        }
        LOG = LogFactory.getLog(clsClass$);
    }

    public InputStreamRequestEntity(InputStream inputStream, String str) {
        this(inputStream, -2L, str);
    }

    private void bufferContent() throws IOException {
        if (this.buffer != null || this.content == null) {
            return;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[4096];
            while (true) {
                int i11 = this.content.read(bArr);
                if (i11 < 0) {
                    this.buffer = byteArrayOutputStream.toByteArray();
                    this.content = null;
                    this.contentLength = r1.length;
                    return;
                }
                byteArrayOutputStream.write(bArr, 0, i11);
            }
        } catch (IOException e11) {
            LOG.error(e11.getMessage(), e11);
            this.buffer = null;
            this.content = null;
            this.contentLength = 0L;
        }
    }

    public InputStream getContent() {
        return this.content;
    }

    @Override // org.apache.commons.httpclient.methods.RequestEntity
    public long getContentLength() throws IOException {
        if (this.contentLength == -2 && this.buffer == null) {
            bufferContent();
        }
        return this.contentLength;
    }

    @Override // org.apache.commons.httpclient.methods.RequestEntity
    public String getContentType() {
        return this.contentType;
    }

    @Override // org.apache.commons.httpclient.methods.RequestEntity
    public boolean isRepeatable() {
        return this.buffer != null;
    }

    @Override // org.apache.commons.httpclient.methods.RequestEntity
    public void writeRequest(OutputStream outputStream) throws IOException {
        if (this.content == null) {
            byte[] bArr = this.buffer;
            if (bArr == null) {
                throw new IllegalStateException("Content must be set before entity is written");
            }
            outputStream.write(bArr);
            return;
        }
        byte[] bArr2 = new byte[4096];
        while (true) {
            int i11 = this.content.read(bArr2);
            if (i11 < 0) {
                return;
            } else {
                outputStream.write(bArr2, 0, i11);
            }
        }
    }

    public InputStreamRequestEntity(InputStream inputStream, long j11) {
        this(inputStream, j11, null);
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e11) {
            throw new NoClassDefFoundError(e11.getMessage());
        }
    }

    public InputStreamRequestEntity(InputStream inputStream, long j11, String str) {
        this.buffer = null;
        if (inputStream != null) {
            this.content = inputStream;
            this.contentLength = j11;
            this.contentType = str;
            return;
        }
        throw new IllegalArgumentException("The content cannot be null");
    }
}
