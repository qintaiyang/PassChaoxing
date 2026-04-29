package com.chaoxing.mobile.widget;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import org.apache.http.entity.mime.HttpMultipartMode;
import org.apache.http.entity.mime.MultipartEntity;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.widget.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23404e extends MultipartEntity {

    /* renamed from: a */
    public b f86523a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.e$b */
    public interface b {
        /* renamed from: a */
        void m93881a(long totalUploaded);
    }

    public C23404e() {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.e$a */
    public static class a extends FilterOutputStream {

        /* renamed from: a */
        public final b f86524a;

        /* renamed from: b */
        public long f86525b;

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] b11, int off, int len) throws IOException {
            ((FilterOutputStream) this).out.write(b11, off, len);
            long j11 = this.f86525b + len;
            this.f86525b = j11;
            this.f86524a.m93881a(j11);
        }

        public a(final OutputStream out, final b listener) {
            super(out);
            this.f86524a = listener;
            this.f86525b = 0L;
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(int b11) throws IOException {
            ((FilterOutputStream) this).out.write(b11);
            long j11 = this.f86525b + 1;
            this.f86525b = j11;
            this.f86524a.m93881a(j11);
        }
    }

    public C23404e(final HttpMultipartMode mode) {
        super(mode);
        this.f86523a = null;
    }

    /* renamed from: a */
    public void m93880a(final b listener) {
        this.f86523a = listener;
    }

    @Override // org.apache.http.entity.mime.MultipartEntity, org.apache.http.HttpEntity
    public void writeTo(final OutputStream outstream) throws IOException {
        super.writeTo(new a(outstream, this.f86523a));
    }

    public C23404e(final HttpMultipartMode mode, final b listener) {
        super(mode);
        this.f86523a = listener;
    }

    public C23404e(HttpMultipartMode mode, final String boundary, final Charset charset, final b listener) {
        super(mode, boundary, charset);
        this.f86523a = listener;
    }
}
