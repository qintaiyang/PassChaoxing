package com.squareup.moshi;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import okio.AbstractC38242u;
import okio.C38223l;
import okio.C38239s0;
import okio.InterfaceC38192e1;
import okio.InterfaceC38226m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.squareup.moshi.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C30162p extends AbstractC30163q {

    /* renamed from: k */
    public Object[] f114727k = new Object[32];

    /* renamed from: l */
    @Nullable
    public String f114728l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.p$a */
    public class a extends AbstractC38242u {

        /* renamed from: a */
        public final /* synthetic */ C38223l f114729a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC38192e1 interfaceC38192e1, C38223l c38223l) {
            super(interfaceC38192e1);
            this.f114729a = c38223l;
        }

        @Override // okio.AbstractC38242u, okio.InterfaceC38192e1, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (C30162p.this.m122105o0() == 9) {
                C30162p c30162p = C30162p.this;
                Object[] objArr = c30162p.f114727k;
                int i11 = c30162p.f114731a;
                if (objArr[i11] == null) {
                    c30162p.f114731a = i11 - 1;
                    Object objM121993u0 = JsonReader.m121969p0(this.f114729a).m121993u0();
                    C30162p c30162p2 = C30162p.this;
                    boolean z11 = c30162p2.f114737g;
                    c30162p2.f114737g = true;
                    try {
                        c30162p2.m122095G0(objM121993u0);
                        C30162p c30162p3 = C30162p.this;
                        c30162p3.f114737g = z11;
                        int[] iArr = c30162p3.f114734d;
                        int i12 = c30162p3.f114731a - 1;
                        iArr[i12] = iArr[i12] + 1;
                        return;
                    } catch (Throwable th2) {
                        C30162p.this.f114737g = z11;
                        throw th2;
                    }
                }
            }
            throw new AssertionError();
        }
    }

    @Override // com.squareup.moshi.AbstractC30163q
    /* renamed from: A0 */
    public AbstractC30163q mo122067A0(@Nullable Number number) throws IOException {
        if ((number instanceof Byte) || (number instanceof Short) || (number instanceof Integer) || (number instanceof Long)) {
            return mo122085y0(number.longValue());
        }
        if ((number instanceof Float) || (number instanceof Double)) {
            return mo122084x0(number.doubleValue());
        }
        if (number == null) {
            return mo122080m0();
        }
        BigDecimal bigDecimal = number instanceof BigDecimal ? (BigDecimal) number : new BigDecimal(number.toString());
        if (this.f114738h) {
            this.f114738h = false;
            return mo122079l0(bigDecimal.toString());
        }
        m122095G0(bigDecimal);
        int[] iArr = this.f114734d;
        int i11 = this.f114731a - 1;
        iArr[i11] = iArr[i11] + 1;
        return this;
    }

    @Override // com.squareup.moshi.AbstractC30163q
    /* renamed from: B0 */
    public AbstractC30163q mo122068B0(@Nullable String str) throws IOException {
        if (this.f114738h) {
            this.f114738h = false;
            return mo122079l0(str);
        }
        m122095G0(str);
        int[] iArr = this.f114734d;
        int i11 = this.f114731a - 1;
        iArr[i11] = iArr[i11] + 1;
        return this;
    }

    @Override // com.squareup.moshi.AbstractC30163q
    /* renamed from: D0 */
    public AbstractC30163q mo122069D0(boolean z11) throws IOException {
        if (this.f114738h) {
            throw new IllegalStateException("Boolean cannot be used as a map key in JSON at path " + getPath());
        }
        m122095G0(Boolean.valueOf(z11));
        int[] iArr = this.f114734d;
        int i11 = this.f114731a - 1;
        iArr[i11] = iArr[i11] + 1;
        return this;
    }

    @Override // com.squareup.moshi.AbstractC30163q
    /* renamed from: E0 */
    public InterfaceC38226m mo122070E0() {
        if (this.f114738h) {
            throw new IllegalStateException("BufferedSink cannot be used as a map key in JSON at path " + getPath());
        }
        if (m122105o0() == 9) {
            throw new IllegalStateException("Sink from valueSink() was not closed");
        }
        m122108q0(9);
        C38223l c38223l = new C38223l();
        return C38239s0.m157769d(new a(c38223l, c38223l));
    }

    /* renamed from: H0 */
    public Object m122096H0() {
        int i11 = this.f114731a;
        if (i11 > 1 || (i11 == 1 && this.f114732b[i11 - 1] != 7)) {
            throw new IllegalStateException("Incomplete document");
        }
        return this.f114727k[0];
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        int i11 = this.f114731a;
        if (i11 > 1 || (i11 == 1 && this.f114732b[i11 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f114731a = 0;
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        if (this.f114731a == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
    }

    @Override // com.squareup.moshi.AbstractC30163q
    /* renamed from: g */
    public AbstractC30163q mo122077g() throws IOException {
        if (this.f114738h) {
            throw new IllegalStateException("Array cannot be used as a map key in JSON at path " + getPath());
        }
        int i11 = this.f114731a;
        int i12 = this.f114739i;
        if (i11 == i12 && this.f114732b[i11 - 1] == 1) {
            this.f114739i = ~i12;
            return this;
        }
        m122104j();
        ArrayList arrayList = new ArrayList();
        m122095G0(arrayList);
        Object[] objArr = this.f114727k;
        int i13 = this.f114731a;
        objArr[i13] = arrayList;
        this.f114734d[i13] = 0;
        m122108q0(1);
        return this;
    }

    @Override // com.squareup.moshi.AbstractC30163q
    /* renamed from: i */
    public AbstractC30163q mo122078i() throws IOException {
        if (this.f114738h) {
            throw new IllegalStateException("Object cannot be used as a map key in JSON at path " + getPath());
        }
        int i11 = this.f114731a;
        int i12 = this.f114739i;
        if (i11 == i12 && this.f114732b[i11 - 1] == 3) {
            this.f114739i = ~i12;
            return this;
        }
        m122104j();
        LinkedHashTreeMap linkedHashTreeMap = new LinkedHashTreeMap();
        m122095G0(linkedHashTreeMap);
        this.f114727k[this.f114731a] = linkedHashTreeMap;
        m122108q0(3);
        return this;
    }

    @Override // com.squareup.moshi.AbstractC30163q
    /* renamed from: l0 */
    public AbstractC30163q mo122079l0(String str) throws IOException {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.f114731a == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        if (m122105o0() != 3 || this.f114728l != null || this.f114738h) {
            throw new IllegalStateException("Nesting problem.");
        }
        this.f114728l = str;
        this.f114733c[this.f114731a - 1] = str;
        return this;
    }

    @Override // com.squareup.moshi.AbstractC30163q
    /* renamed from: m0 */
    public AbstractC30163q mo122080m0() throws IOException {
        if (this.f114738h) {
            throw new IllegalStateException("null cannot be used as a map key in JSON at path " + getPath());
        }
        m122095G0(null);
        int[] iArr = this.f114734d;
        int i11 = this.f114731a - 1;
        iArr[i11] = iArr[i11] + 1;
        return this;
    }

    @Override // com.squareup.moshi.AbstractC30163q
    /* renamed from: x0 */
    public AbstractC30163q mo122084x0(double d11) throws IOException {
        if (!this.f114736f && (Double.isNaN(d11) || d11 == Double.NEGATIVE_INFINITY || d11 == Double.POSITIVE_INFINITY)) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + d11);
        }
        if (this.f114738h) {
            this.f114738h = false;
            return mo122079l0(Double.toString(d11));
        }
        m122095G0(Double.valueOf(d11));
        int[] iArr = this.f114734d;
        int i11 = this.f114731a - 1;
        iArr[i11] = iArr[i11] + 1;
        return this;
    }

    @Override // com.squareup.moshi.AbstractC30163q
    /* renamed from: y0 */
    public AbstractC30163q mo122085y0(long j11) throws IOException {
        if (this.f114738h) {
            this.f114738h = false;
            return mo122079l0(Long.toString(j11));
        }
        m122095G0(Long.valueOf(j11));
        int[] iArr = this.f114734d;
        int i11 = this.f114731a - 1;
        iArr[i11] = iArr[i11] + 1;
        return this;
    }

    @Override // com.squareup.moshi.AbstractC30163q
    /* renamed from: z0 */
    public AbstractC30163q mo122086z0(@Nullable Boolean bool) throws IOException {
        if (this.f114738h) {
            throw new IllegalStateException("Boolean cannot be used as a map key in JSON at path " + getPath());
        }
        m122095G0(bool);
        int[] iArr = this.f114734d;
        int i11 = this.f114731a - 1;
        iArr[i11] = iArr[i11] + 1;
        return this;
    }

    public C30162p() {
        m122108q0(6);
    }

    /* renamed from: G0 */
    public final C30162p m122095G0(@Nullable Object obj) {
        String str;
        Object objPut;
        int iM122105o0 = m122105o0();
        int i11 = this.f114731a;
        if (i11 == 1) {
            if (iM122105o0 == 6) {
                this.f114732b[i11 - 1] = 7;
                this.f114727k[i11 - 1] = obj;
                return this;
            }
            throw new IllegalStateException("JSON must have only one top-level value.");
        }
        if (iM122105o0 == 3 && (str = this.f114728l) != null) {
            if ((obj == null && !this.f114737g) || (objPut = ((Map) this.f114727k[i11 - 1]).put(str, obj)) == null) {
                this.f114728l = null;
                return this;
            }
            throw new IllegalArgumentException("Map key '" + this.f114728l + "' has multiple values at path " + getPath() + ": " + objPut + " and " + obj);
        }
        if (iM122105o0 == 1) {
            ((List) this.f114727k[i11 - 1]).add(obj);
            return this;
        }
        if (iM122105o0 == 9) {
            throw new IllegalStateException("Sink from valueSink() was not closed");
        }
        throw new IllegalStateException("Nesting problem.");
    }

    @Override // com.squareup.moshi.AbstractC30163q
    /* renamed from: p */
    public AbstractC30163q mo122081p() throws IOException {
        if (m122105o0() == 1) {
            int i11 = this.f114731a;
            int i12 = this.f114739i;
            if (i11 == (~i12)) {
                this.f114739i = ~i12;
                return this;
            }
            int i13 = i11 - 1;
            this.f114731a = i13;
            this.f114727k[i13] = null;
            int[] iArr = this.f114734d;
            int i14 = i11 - 2;
            iArr[i14] = iArr[i14] + 1;
            return this;
        }
        throw new IllegalStateException("Nesting problem.");
    }

    @Override // com.squareup.moshi.AbstractC30163q
    /* renamed from: v */
    public AbstractC30163q mo122083v() throws IOException {
        if (m122105o0() == 3) {
            if (this.f114728l == null) {
                int i11 = this.f114731a;
                int i12 = this.f114739i;
                if (i11 == (~i12)) {
                    this.f114739i = ~i12;
                    return this;
                }
                this.f114738h = false;
                int i13 = i11 - 1;
                this.f114731a = i13;
                this.f114727k[i13] = null;
                this.f114733c[i13] = null;
                int[] iArr = this.f114734d;
                int i14 = i11 - 2;
                iArr[i14] = iArr[i14] + 1;
                return this;
            }
            throw new IllegalStateException("Dangling name: " + this.f114728l);
        }
        throw new IllegalStateException("Nesting problem.");
    }
}
