package com.google.gson.internal.bind;

import com.google.gson.AbstractC26866i;
import com.google.gson.C26863f;
import com.google.gson.C26940j;
import com.google.gson.C26941k;
import com.google.gson.C26943m;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import p052bx.C3033c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.gson.internal.bind.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C26924b extends C3033c {

    /* renamed from: p */
    public static final Writer f101453p = new a();

    /* renamed from: q */
    public static final C26943m f101454q = new C26943m("closed");

    /* renamed from: m */
    public final List<AbstractC26866i> f101455m;

    /* renamed from: n */
    public String f101456n;

    /* renamed from: o */
    public AbstractC26866i f101457o;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.internal.bind.b$a */
    public class a extends Writer {
        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            throw new AssertionError();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i11, int i12) {
            throw new AssertionError();
        }
    }

    public C26924b() {
        super(f101453p);
        this.f101455m = new ArrayList();
        this.f101457o = C26940j.f101486a;
    }

    @Override // p052bx.C3033c
    /* renamed from: A0 */
    public C3033c mo4745A0(long j11) throws IOException {
        m108214I0(new C26943m(Long.valueOf(j11)));
        return this;
    }

    @Override // p052bx.C3033c
    /* renamed from: B0 */
    public C3033c mo4746B0(Boolean bool) throws IOException {
        if (bool == null) {
            return mo4761o0();
        }
        m108214I0(new C26943m(bool));
        return this;
    }

    @Override // p052bx.C3033c
    /* renamed from: C0 */
    public C3033c mo4747C0(Number number) throws IOException {
        if (number == null) {
            return mo4761o0();
        }
        if (!m4753f0()) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        m108214I0(new C26943m(number));
        return this;
    }

    @Override // p052bx.C3033c
    /* renamed from: D0 */
    public C3033c mo4749D0(String str) throws IOException {
        if (str == null) {
            return mo4761o0();
        }
        m108214I0(new C26943m(str));
        return this;
    }

    @Override // p052bx.C3033c
    /* renamed from: E0 */
    public C3033c mo4750E0(boolean z11) throws IOException {
        m108214I0(new C26943m(Boolean.valueOf(z11)));
        return this;
    }

    /* renamed from: G0 */
    public AbstractC26866i m108212G0() {
        if (this.f101455m.isEmpty()) {
            return this.f101457o;
        }
        throw new IllegalStateException("Expected one JSON element but was " + this.f101455m);
    }

    /* renamed from: H0 */
    public final AbstractC26866i m108213H0() {
        return this.f101455m.get(r0.size() - 1);
    }

    /* renamed from: I0 */
    public final void m108214I0(AbstractC26866i abstractC26866i) {
        if (this.f101456n != null) {
            if (!abstractC26866i.m108035y() || m4748D()) {
                ((C26941k) m108213H0()).m108256B(this.f101456n, abstractC26866i);
            }
            this.f101456n = null;
            return;
        }
        if (this.f101455m.isEmpty()) {
            this.f101457o = abstractC26866i;
            return;
        }
        AbstractC26866i abstractC26866iM108213H0 = m108213H0();
        if (!(abstractC26866iM108213H0 instanceof C26863f)) {
            throw new IllegalStateException();
        }
        ((C26863f) abstractC26866iM108213H0).m108001B(abstractC26866i);
    }

    @Override // p052bx.C3033c, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f101455m.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        this.f101455m.add(f101454q);
    }

    @Override // p052bx.C3033c
    /* renamed from: i */
    public C3033c mo4756i() throws IOException {
        C26863f c26863f = new C26863f();
        m108214I0(c26863f);
        this.f101455m.add(c26863f);
        return this;
    }

    @Override // p052bx.C3033c
    /* renamed from: j */
    public C3033c mo4757j() throws IOException {
        C26941k c26941k = new C26941k();
        m108214I0(c26941k);
        this.f101455m.add(c26941k);
        return this;
    }

    @Override // p052bx.C3033c
    /* renamed from: l0 */
    public C3033c mo4758l0(String str) throws IOException {
        throw new UnsupportedOperationException();
    }

    @Override // p052bx.C3033c
    /* renamed from: m0 */
    public C3033c mo4759m0(String str) throws IOException {
        Objects.requireNonNull(str, "name == null");
        if (this.f101455m.isEmpty() || this.f101456n != null) {
            throw new IllegalStateException();
        }
        if (!(m108213H0() instanceof C26941k)) {
            throw new IllegalStateException();
        }
        this.f101456n = str;
        return this;
    }

    @Override // p052bx.C3033c
    /* renamed from: o0 */
    public C3033c mo4761o0() throws IOException {
        m108214I0(C26940j.f101486a);
        return this;
    }

    @Override // p052bx.C3033c
    /* renamed from: q */
    public C3033c mo4764q() throws IOException {
        if (this.f101455m.isEmpty() || this.f101456n != null) {
            throw new IllegalStateException();
        }
        if (!(m108213H0() instanceof C26863f)) {
            throw new IllegalStateException();
        }
        this.f101455m.remove(r0.size() - 1);
        return this;
    }

    @Override // p052bx.C3033c
    /* renamed from: v */
    public C3033c mo4770v() throws IOException {
        if (this.f101455m.isEmpty() || this.f101456n != null) {
            throw new IllegalStateException();
        }
        if (!(m108213H0() instanceof C26941k)) {
            throw new IllegalStateException();
        }
        this.f101455m.remove(r0.size() - 1);
        return this;
    }

    @Override // p052bx.C3033c
    /* renamed from: y0 */
    public C3033c mo4774y0(double d11) throws IOException {
        if (!m4753f0() && (Double.isNaN(d11) || Double.isInfinite(d11))) {
            throw new IllegalArgumentException("JSON forbids NaN and infinities: " + d11);
        }
        m108214I0(new C26943m(Double.valueOf(d11)));
        return this;
    }

    @Override // p052bx.C3033c
    /* renamed from: z0 */
    public C3033c mo4775z0(float f11) throws IOException {
        if (!m4753f0() && (Float.isNaN(f11) || Float.isInfinite(f11))) {
            throw new IllegalArgumentException("JSON forbids NaN and infinities: " + f11);
        }
        m108214I0(new C26943m(Float.valueOf(f11)));
        return this;
    }

    @Override // p052bx.C3033c, java.io.Flushable
    public void flush() throws IOException {
    }
}
