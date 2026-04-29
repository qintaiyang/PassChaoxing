package com.chaoxing.mobile.util;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import org.apache.http.entity.mime.HttpMultipartMode;
import org.apache.http.entity.mime.MultipartEntity;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.util.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22772i extends MultipartEntity {

    /* renamed from: a */
    public final b f84146a;

    /* renamed from: b */
    public boolean f84147b;

    /* renamed from: c */
    public a f84148c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.util.i$b */
    public interface b {
        /* renamed from: a */
        void m91354a(long num);
    }

    public C22772i(final b listener) {
        this.f84147b = false;
        this.f84146a = listener;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.util.i$a */
    public static class a extends FilterOutputStream {

        /* renamed from: a */
        public final b f84149a;

        /* renamed from: b */
        public long f84150b;

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] b11, int off, int len) throws IOException {
            ((FilterOutputStream) this).out.write(b11, off, len);
            long j11 = this.f84150b + len;
            this.f84150b = j11;
            this.f84149a.m91354a(j11);
        }

        public a(final OutputStream out, final b listener) {
            super(out);
            this.f84149a = listener;
            this.f84150b = 0L;
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(int b11) throws IOException {
            ((FilterOutputStream) this).out.write(b11);
            long j11 = this.f84150b + 1;
            this.f84150b = j11;
            this.f84149a.m91354a(j11);
        }
    }

    /* renamed from: a */
    public boolean m91352a() {
        return this.f84147b;
    }

    /* renamed from: b */
    public void m91353b(boolean isCancel) {
        this.f84147b = isCancel;
    }

    @Override // org.apache.http.entity.mime.MultipartEntity, org.apache.http.HttpEntity
    public void writeTo(final OutputStream outstream) throws IOException {
        if (this.f84147b) {
            return;
        }
        if (this.f84148c == null) {
            this.f84148c = new a(outstream, this.f84146a);
        }
        super.writeTo(this.f84148c);
    }

    public C22772i(final HttpMultipartMode mode, final b listener) {
        super(mode);
        this.f84147b = false;
        this.f84146a = listener;
    }

    public C22772i(HttpMultipartMode mode, final String boundary, final Charset charset, final b listener) {
        super(mode, boundary, charset);
        this.f84147b = false;
        this.f84146a = listener;
    }
}
