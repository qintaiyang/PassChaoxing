package com.rongkecloud.sdkbase.http;

import com.rongkecloud.android.http.mime.HttpMultipartMode;
import com.rongkecloud.android.http.mime.MultipartEntity;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class CustomMultipartEntity extends MultipartEntity {
    private final ProgressListener listener;
    private String mDescription;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface ProgressListener {
        void infor(String str, long j11, long j12);

        void transferred(long j11, long j12);
    }

    public CustomMultipartEntity(ProgressListener progressListener) {
        this.listener = progressListener;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class CountingOutputStream extends FilterOutputStream {
        private final String description;
        private final ProgressListener listener;
        private final long total;
        private long transferred;

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i11, int i12) throws IOException {
            ((FilterOutputStream) this).out.write(bArr, i11, i12);
            long j11 = this.transferred + i12;
            this.transferred = j11;
            this.listener.transferred(j11, this.total);
            this.listener.infor(this.description, this.transferred, this.total);
        }

        public CountingOutputStream(OutputStream outputStream, ProgressListener progressListener, String str, long j11) {
            super(outputStream);
            this.listener = progressListener;
            this.description = str;
            this.total = j11;
            this.transferred = 0L;
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(int i11) throws IOException {
            ((FilterOutputStream) this).out.write(i11);
            long j11 = this.transferred + 1;
            this.transferred = j11;
            this.listener.transferred(j11, this.total);
            this.listener.infor(this.description, this.transferred, this.total);
        }
    }

    public void setDescription(String str) {
        this.mDescription = str;
    }

    @Override // com.rongkecloud.android.http.mime.MultipartEntity, org.apache.http.HttpEntity
    public void writeTo(OutputStream outputStream) throws IOException {
        super.writeTo(new CountingOutputStream(outputStream, this.listener, this.mDescription, getContentLength()));
    }

    public CustomMultipartEntity(HttpMultipartMode httpMultipartMode, ProgressListener progressListener) {
        super(httpMultipartMode);
        this.listener = progressListener;
    }

    public CustomMultipartEntity(HttpMultipartMode httpMultipartMode, String str, Charset charset, ProgressListener progressListener) {
        super(httpMultipartMode, str, charset);
        this.listener = progressListener;
    }
}
