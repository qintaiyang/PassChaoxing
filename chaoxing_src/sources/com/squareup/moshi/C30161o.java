package com.squareup.moshi;

import java.io.IOException;
import okio.BufferedSource;
import okio.ByteString;
import okio.C38204i1;
import okio.C38223l;
import okio.InterfaceC38198g1;
import org.apache.http.message.BasicHeaderValueFormatter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.squareup.moshi.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C30161o implements InterfaceC38198g1 {

    /* renamed from: h */
    public static final ByteString f114714h = ByteString.encodeUtf8("[]{}\"'/#");

    /* renamed from: i */
    public static final ByteString f114715i = ByteString.encodeUtf8("'\\");

    /* renamed from: j */
    public static final ByteString f114716j = ByteString.encodeUtf8(BasicHeaderValueFormatter.UNSAFE_CHARS);

    /* renamed from: k */
    public static final ByteString f114717k = ByteString.encodeUtf8("\r\n");

    /* renamed from: l */
    public static final ByteString f114718l = ByteString.encodeUtf8("*");

    /* renamed from: m */
    public static final ByteString f114719m = ByteString.EMPTY;

    /* renamed from: a */
    public final BufferedSource f114720a;

    /* renamed from: b */
    public final C38223l f114721b;

    /* renamed from: c */
    public final C38223l f114722c;

    /* renamed from: d */
    public ByteString f114723d;

    /* renamed from: e */
    public int f114724e;

    /* renamed from: f */
    public long f114725f;

    /* renamed from: g */
    public boolean f114726g;

    public C30161o(BufferedSource bufferedSource) {
        this(bufferedSource, new C38223l(), f114714h, 0);
    }

    @Override // okio.InterfaceC38198g1, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f114726g = true;
    }

    /* renamed from: h */
    public void m122093h() throws IOException {
        this.f114726g = true;
        while (this.f114723d != f114719m) {
            m122092g(8192L);
            this.f114720a.skip(this.f114725f);
        }
    }

    public C30161o(BufferedSource bufferedSource, C38223l c38223l, ByteString byteString, int i11) {
        this.f114725f = 0L;
        this.f114726g = false;
        this.f114720a = bufferedSource;
        this.f114721b = bufferedSource.getBuffer();
        this.f114722c = c38223l;
        this.f114723d = byteString;
        this.f114724e = i11;
    }

    /* renamed from: g */
    public final void m122092g(long j11) throws IOException {
        while (true) {
            long j12 = this.f114725f;
            if (j12 >= j11) {
                return;
            }
            ByteString byteString = this.f114723d;
            ByteString byteString2 = f114719m;
            if (byteString == byteString2) {
                return;
            }
            if (j12 == this.f114721b.size()) {
                if (this.f114725f > 0) {
                    return;
                } else {
                    this.f114720a.mo157150b0(1L);
                }
            }
            long jMo157164u = this.f114721b.mo157164u(this.f114723d, this.f114725f);
            if (jMo157164u == -1) {
                this.f114725f = this.f114721b.size();
            } else {
                byte bM157685s0 = this.f114721b.m157685s0(jMo157164u);
                ByteString byteString3 = this.f114723d;
                ByteString byteString4 = f114714h;
                if (byteString3 == byteString4) {
                    if (bM157685s0 == 34) {
                        this.f114723d = f114716j;
                        this.f114725f = jMo157164u + 1;
                    } else if (bM157685s0 == 35) {
                        this.f114723d = f114717k;
                        this.f114725f = jMo157164u + 1;
                    } else if (bM157685s0 == 39) {
                        this.f114723d = f114715i;
                        this.f114725f = jMo157164u + 1;
                    } else if (bM157685s0 != 47) {
                        if (bM157685s0 != 91) {
                            if (bM157685s0 != 93) {
                                if (bM157685s0 != 123) {
                                    if (bM157685s0 != 125) {
                                    }
                                }
                            }
                            int i11 = this.f114724e - 1;
                            this.f114724e = i11;
                            if (i11 == 0) {
                                this.f114723d = byteString2;
                            }
                            this.f114725f = jMo157164u + 1;
                        }
                        this.f114724e++;
                        this.f114725f = jMo157164u + 1;
                    } else {
                        long j13 = 2 + jMo157164u;
                        this.f114720a.mo157150b0(j13);
                        long j14 = jMo157164u + 1;
                        byte bM157685s02 = this.f114721b.m157685s0(j14);
                        if (bM157685s02 == 47) {
                            this.f114723d = f114717k;
                            this.f114725f = j13;
                        } else if (bM157685s02 == 42) {
                            this.f114723d = f114718l;
                            this.f114725f = j13;
                        } else {
                            this.f114725f = j14;
                        }
                    }
                } else if (byteString3 == f114715i || byteString3 == f114716j) {
                    if (bM157685s0 == 92) {
                        long j15 = jMo157164u + 2;
                        this.f114720a.mo157150b0(j15);
                        this.f114725f = j15;
                    } else {
                        if (this.f114724e > 0) {
                            byteString2 = byteString4;
                        }
                        this.f114723d = byteString2;
                        this.f114725f = jMo157164u + 1;
                    }
                } else if (byteString3 == f114718l) {
                    long j16 = 2 + jMo157164u;
                    this.f114720a.mo157150b0(j16);
                    long j17 = jMo157164u + 1;
                    if (this.f114721b.m157685s0(j17) == 47) {
                        this.f114725f = j16;
                        this.f114723d = byteString4;
                    } else {
                        this.f114725f = j17;
                    }
                } else {
                    if (byteString3 != f114717k) {
                        throw new AssertionError();
                    }
                    this.f114725f = jMo157164u + 1;
                    this.f114723d = byteString4;
                }
            }
        }
    }

    @Override // okio.InterfaceC38198g1
    public long read(C38223l c38223l, long j11) throws IOException {
        if (this.f114726g) {
            throw new IllegalStateException("closed");
        }
        if (j11 == 0) {
            return 0L;
        }
        if (!this.f114722c.mo157153d0()) {
            long j12 = this.f114722c.read(c38223l, j11);
            long j13 = j11 - j12;
            if (!this.f114721b.mo157153d0()) {
                long j14 = read(c38223l, j13);
                if (j14 != -1) {
                    return j14 + j12;
                }
            }
            return j12;
        }
        m122092g(j11);
        long j15 = this.f114725f;
        if (j15 == 0) {
            if (this.f114723d == f114719m) {
                return -1L;
            }
            throw new AssertionError();
        }
        long jMin = Math.min(j11, j15);
        c38223l.write(this.f114721b, jMin);
        this.f114725f -= jMin;
        return jMin;
    }

    @Override // okio.InterfaceC38198g1
    public C38204i1 timeout() {
        return this.f114720a.timeout();
    }
}
