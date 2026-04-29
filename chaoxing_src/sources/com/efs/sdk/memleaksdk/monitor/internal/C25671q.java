package com.efs.sdk.memleaksdk.monitor.internal;

import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
final class C25671q implements InterfaceC25668n {

    /* renamed from: a */
    public final C25666l f98174a = new C25666l();

    /* renamed from: b */
    public final InterfaceC25676v f98175b;

    /* renamed from: c */
    boolean f98176c;

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25668n
    /* renamed from: a */
    public String mo104994a(long j11) throws IOException {
        m105027d(j11);
        return this.f98174a.mo104994a(j11);
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25676v
    /* renamed from: b */
    public long mo104998b(C25666l c25666l, long j11) throws IOException {
        if (c25666l == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j11 < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j11);
        }
        if (this.f98176c) {
            throw new IllegalStateException("closed");
        }
        C25666l c25666l2 = this.f98174a;
        if (c25666l2.f98165b == 0 && this.f98175b.mo104998b(c25666l2, 8192L) == -1) {
            return -1L;
        }
        return this.f98174a.mo104998b(c25666l, Math.min(j11, this.f98174a.f98165b));
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25668n
    /* renamed from: c */
    public byte mo105002c() throws IOException {
        m105027d(1L);
        return this.f98174a.mo105002c();
    }

    /* renamed from: d */
    public void m105027d(long j11) throws IOException {
        if (!m105028e(j11)) {
            throw new EOFException();
        }
    }

    /* renamed from: e */
    public boolean m105028e(long j11) throws IOException {
        C25666l c25666l;
        if (j11 < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j11);
        }
        if (this.f98176c) {
            throw new IllegalStateException("closed");
        }
        do {
            c25666l = this.f98174a;
            if (c25666l.f98165b >= j11) {
                return true;
            }
        } while (this.f98175b.mo104998b(c25666l, 8192L) != -1);
        return false;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25676v, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() throws IOException {
        if (this.f98176c) {
            return;
        }
        this.f98176c = true;
        this.f98175b.close();
        this.f98174a.m105007g();
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25668n
    /* renamed from: d */
    public short mo105004d() throws IOException {
        m105027d(2L);
        return this.f98174a.mo105004d();
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25668n
    /* renamed from: f */
    public long mo105006f() throws IOException {
        m105027d(8L);
        return this.f98174a.mo105006f();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f98176c;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        C25666l c25666l = this.f98174a;
        if (c25666l.f98165b == 0 && this.f98175b.mo104998b(c25666l, 8192L) == -1) {
            return -1;
        }
        return this.f98174a.read(byteBuffer);
    }

    public String toString() {
        return "buffer(" + this.f98175b + ")";
    }

    public C25671q(InterfaceC25676v interfaceC25676v) {
        if (interfaceC25676v != null) {
            this.f98175b = interfaceC25676v;
            return;
        }
        throw new NullPointerException("source == null");
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25668n
    /* renamed from: a */
    public String mo104995a(long j11, Charset charset) throws IOException {
        m105027d(j11);
        if (charset != null) {
            return this.f98174a.mo104995a(j11, charset);
        }
        throw new IllegalArgumentException("charset == null");
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25668n
    /* renamed from: c */
    public void mo105003c(long j11) throws IOException {
        if (this.f98176c) {
            throw new IllegalStateException("closed");
        }
        while (j11 > 0) {
            C25666l c25666l = this.f98174a;
            if (c25666l.f98165b == 0 && this.f98175b.mo104998b(c25666l, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j11, this.f98174a.m104990a());
            this.f98174a.mo105003c(jMin);
            j11 -= jMin;
        }
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25668n
    /* renamed from: a */
    public long mo104991a(byte b11) throws IOException {
        return m105026a(b11, 0L, Long.MAX_VALUE);
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25668n
    /* renamed from: e */
    public int mo105005e() throws IOException {
        m105027d(4L);
        return this.f98174a.mo105005e();
    }

    /* renamed from: a */
    public long m105026a(byte b11, long j11, long j12) throws IOException {
        if (this.f98176c) {
            throw new IllegalStateException("closed");
        }
        if (j11 < 0 || j12 < j11) {
            throw new IllegalArgumentException(String.format("fromIndex=%s toIndex=%s", Long.valueOf(j11), Long.valueOf(j12)));
        }
        long jMax = j11;
        while (jMax < j12) {
            byte b12 = b11;
            long j13 = j12;
            long jM104992a = this.f98174a.m104992a(b12, jMax, j13);
            if (jM104992a != -1) {
                return jM104992a;
            }
            C25666l c25666l = this.f98174a;
            long j14 = c25666l.f98165b;
            if (j14 >= j13 || this.f98175b.mo104998b(c25666l, 8192L) == -1) {
                break;
            }
            jMax = Math.max(jMax, j14);
            b11 = b12;
            j12 = j13;
        }
        return -1L;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25668n
    /* renamed from: b */
    public boolean mo105000b() throws IOException {
        if (this.f98176c) {
            throw new IllegalStateException("closed");
        }
        return this.f98174a.mo105000b() && this.f98175b.mo104998b(this.f98174a, 8192L) == -1;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25668n
    /* renamed from: b */
    public byte[] mo105001b(long j11) throws IOException {
        m105027d(j11);
        return this.f98174a.mo105001b(j11);
    }
}
