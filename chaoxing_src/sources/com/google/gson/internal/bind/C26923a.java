package com.google.gson.internal.bind;

import com.google.gson.AbstractC26866i;
import com.google.gson.C26863f;
import com.google.gson.C26940j;
import com.google.gson.C26941k;
import com.google.gson.C26943m;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import p052bx.C3031a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.gson.internal.bind.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C26923a extends C3031a {

    /* renamed from: V */
    public static final Reader f101446V = new a();

    /* renamed from: W */
    public static final Object f101447W = new Object();

    /* renamed from: R */
    public Object[] f101448R;

    /* renamed from: S */
    public int f101449S;

    /* renamed from: T */
    public String[] f101450T;

    /* renamed from: U */
    public int[] f101451U;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.internal.bind.a$a */
    public class a extends Reader {
        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i11, int i12) {
            throw new AssertionError();
        }
    }

    @Override // p052bx.C3031a, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f101448R = new Object[]{f101447W};
        this.f101449S = 1;
    }

    @Override // p052bx.C3031a
    /* renamed from: f0 */
    public String mo4719f0() {
        return m108211c0(true);
    }

    @Override // p052bx.C3031a
    public String getPath() {
        return m108211c0(false);
    }

    @Override // p052bx.C3031a
    /* renamed from: s0 */
    public String mo4734s0() throws IOException {
        return m108206M0(false);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.internal.bind.a$b */
    public static /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f101452a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            f101452a = iArr;
            try {
                iArr[JsonToken.NAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f101452a[JsonToken.END_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f101452a[JsonToken.END_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f101452a[JsonToken.END_DOCUMENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public C26923a(AbstractC26866i abstractC26866i) {
        super(f101446V);
        this.f101448R = new Object[32];
        this.f101449S = 0;
        this.f101450T = new String[32];
        this.f101451U = new int[32];
        m108210Q0(abstractC26866i);
    }

    /* renamed from: n0 */
    private String m108203n0() {
        return " at path " + getPath();
    }

    /* renamed from: M0 */
    public final String m108206M0(boolean z11) throws IOException {
        m108204K0(JsonToken.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) m108207N0()).next();
        String str = (String) entry.getKey();
        this.f101450T[this.f101449S - 1] = z11 ? "<skipped>" : str;
        m108210Q0(entry.getValue());
        return str;
    }

    /* renamed from: N0 */
    public final Object m108207N0() {
        return this.f101448R[this.f101449S - 1];
    }

    /* renamed from: O0 */
    public final Object m108208O0() {
        Object[] objArr = this.f101448R;
        int i11 = this.f101449S - 1;
        this.f101449S = i11;
        Object obj = objArr[i11];
        objArr[i11] = null;
        return obj;
    }

    /* renamed from: P0 */
    public void m108209P0() throws IOException {
        m108204K0(JsonToken.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) m108207N0()).next();
        m108210Q0(entry.getValue());
        m108210Q0(new C26943m((String) entry.getKey()));
    }

    /* renamed from: Q0 */
    public final void m108210Q0(Object obj) {
        int i11 = this.f101449S;
        Object[] objArr = this.f101448R;
        if (i11 == objArr.length) {
            int i12 = i11 * 2;
            this.f101448R = Arrays.copyOf(objArr, i12);
            this.f101451U = Arrays.copyOf(this.f101451U, i12);
            this.f101450T = (String[]) Arrays.copyOf(this.f101450T, i12);
        }
        Object[] objArr2 = this.f101448R;
        int i13 = this.f101449S;
        this.f101449S = i13 + 1;
        objArr2[i13] = obj;
    }

    /* renamed from: c0 */
    public final String m108211c0(boolean z11) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('$');
        int i11 = 0;
        while (true) {
            int i12 = this.f101449S;
            if (i11 >= i12) {
                return sb2.toString();
            }
            Object[] objArr = this.f101448R;
            Object obj = objArr[i11];
            if (obj instanceof C26863f) {
                i11++;
                if (i11 < i12 && (objArr[i11] instanceof Iterator)) {
                    int i13 = this.f101451U[i11];
                    if (z11 && i13 > 0 && (i11 == i12 - 1 || i11 == i12 - 2)) {
                        i13--;
                    }
                    sb2.append('[');
                    sb2.append(i13);
                    sb2.append(']');
                }
            } else if ((obj instanceof C26941k) && (i11 = i11 + 1) < i12 && (objArr[i11] instanceof Iterator)) {
                sb2.append('.');
                String str = this.f101450T[i11];
                if (str != null) {
                    sb2.append(str);
                }
            }
            i11++;
        }
    }

    @Override // p052bx.C3031a
    /* renamed from: g */
    public void mo4720g() throws IOException {
        m108204K0(JsonToken.BEGIN_ARRAY);
        m108210Q0(((C26863f) m108207N0()).iterator());
        this.f101451U[this.f101449S - 1] = 0;
    }

    @Override // p052bx.C3031a
    /* renamed from: h */
    public void mo4721h() throws IOException {
        m108204K0(JsonToken.BEGIN_OBJECT);
        m108210Q0(((C26941k) m108207N0()).m108263J().iterator());
    }

    @Override // p052bx.C3031a
    /* renamed from: o0 */
    public boolean mo4728o0() throws IOException {
        m108204K0(JsonToken.BOOLEAN);
        boolean zMo108018e = ((C26943m) m108208O0()).mo108018e();
        int i11 = this.f101449S;
        if (i11 > 0) {
            int[] iArr = this.f101451U;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
        }
        return zMo108018e;
    }

    @Override // p052bx.C3031a
    /* renamed from: q */
    public void mo4731q() throws IOException {
        m108204K0(JsonToken.END_ARRAY);
        m108208O0();
        m108208O0();
        int i11 = this.f101449S;
        if (i11 > 0) {
            int[] iArr = this.f101451U;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
        }
    }

    @Override // p052bx.C3031a
    public String toString() {
        return C26923a.class.getSimpleName() + m108203n0();
    }

    @Override // p052bx.C3031a
    /* renamed from: u0 */
    public void mo4736u0() throws IOException {
        m108204K0(JsonToken.NULL);
        m108208O0();
        int i11 = this.f101449S;
        if (i11 > 0) {
            int[] iArr = this.f101451U;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
        }
    }

    @Override // p052bx.C3031a
    /* renamed from: v */
    public void mo4737v() throws IOException {
        m108204K0(JsonToken.END_OBJECT);
        this.f101450T[this.f101449S - 1] = null;
        m108208O0();
        m108208O0();
        int i11 = this.f101449S;
        if (i11 > 0) {
            int[] iArr = this.f101451U;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
        }
    }

    @Override // p052bx.C3031a
    /* renamed from: y0 */
    public JsonToken mo4741y0() throws IOException {
        if (this.f101449S == 0) {
            return JsonToken.END_DOCUMENT;
        }
        Object objM108207N0 = m108207N0();
        if (objM108207N0 instanceof Iterator) {
            boolean z11 = this.f101448R[this.f101449S - 2] instanceof C26941k;
            Iterator it = (Iterator) objM108207N0;
            if (!it.hasNext()) {
                return z11 ? JsonToken.END_OBJECT : JsonToken.END_ARRAY;
            }
            if (z11) {
                return JsonToken.NAME;
            }
            m108210Q0(it.next());
            return mo4741y0();
        }
        if (objM108207N0 instanceof C26941k) {
            return JsonToken.BEGIN_OBJECT;
        }
        if (objM108207N0 instanceof C26863f) {
            return JsonToken.BEGIN_ARRAY;
        }
        if (objM108207N0 instanceof C26943m) {
            C26943m c26943m = (C26943m) objM108207N0;
            if (c26943m.m108281G()) {
                return JsonToken.STRING;
            }
            if (c26943m.m108279C()) {
                return JsonToken.BOOLEAN;
            }
            if (c26943m.m108280F()) {
                return JsonToken.NUMBER;
            }
            throw new AssertionError();
        }
        if (objM108207N0 instanceof C26940j) {
            return JsonToken.NULL;
        }
        if (objM108207N0 == f101447W) {
            throw new IllegalStateException("JsonReader is closed");
        }
        throw new MalformedJsonException("Custom JsonElement subclass " + objM108207N0.getClass().getName() + " is not supported");
    }

    @Override // p052bx.C3031a
    /* renamed from: I0 */
    public void mo4717I0() throws IOException {
        int i11 = b.f101452a[mo4741y0().ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 4) {
                        m108208O0();
                        int i12 = this.f101449S;
                        if (i12 > 0) {
                            int[] iArr = this.f101451U;
                            int i13 = i12 - 1;
                            iArr[i13] = iArr[i13] + 1;
                            return;
                        }
                        return;
                    }
                    return;
                }
                mo4737v();
                return;
            }
            mo4731q();
            return;
        }
        m108206M0(true);
    }

    /* renamed from: K0 */
    public final void m108204K0(JsonToken jsonToken) throws IOException {
        if (mo4741y0() == jsonToken) {
            return;
        }
        throw new IllegalStateException("Expected " + jsonToken + " but was " + mo4741y0() + m108203n0());
    }

    /* renamed from: L0 */
    public AbstractC26866i m108205L0() throws IOException {
        JsonToken jsonTokenMo4741y0 = mo4741y0();
        if (jsonTokenMo4741y0 != JsonToken.NAME && jsonTokenMo4741y0 != JsonToken.END_ARRAY && jsonTokenMo4741y0 != JsonToken.END_OBJECT && jsonTokenMo4741y0 != JsonToken.END_DOCUMENT) {
            AbstractC26866i abstractC26866i = (AbstractC26866i) m108207N0();
            mo4717I0();
            return abstractC26866i;
        }
        throw new IllegalStateException("Unexpected " + jsonTokenMo4741y0 + " when reading a JsonElement.");
    }

    @Override // p052bx.C3031a
    /* renamed from: i0 */
    public boolean mo4723i0() throws IOException {
        JsonToken jsonTokenMo4741y0 = mo4741y0();
        if (jsonTokenMo4741y0 != JsonToken.END_OBJECT && jsonTokenMo4741y0 != JsonToken.END_ARRAY && jsonTokenMo4741y0 != JsonToken.END_DOCUMENT) {
            return true;
        }
        return false;
    }

    @Override // p052bx.C3031a
    /* renamed from: p0 */
    public double mo4730p0() throws IOException {
        JsonToken jsonTokenMo4741y0 = mo4741y0();
        JsonToken jsonToken = JsonToken.NUMBER;
        if (jsonTokenMo4741y0 != jsonToken && jsonTokenMo4741y0 != JsonToken.STRING) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + jsonTokenMo4741y0 + m108203n0());
        }
        double dMo108021i = ((C26943m) m108207N0()).mo108021i();
        if (!m4725l0() && (Double.isNaN(dMo108021i) || Double.isInfinite(dMo108021i))) {
            throw new MalformedJsonException("JSON forbids NaN and infinities: " + dMo108021i);
        }
        m108208O0();
        int i11 = this.f101449S;
        if (i11 > 0) {
            int[] iArr = this.f101451U;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
        }
        return dMo108021i;
    }

    @Override // p052bx.C3031a
    /* renamed from: q0 */
    public int mo4732q0() throws IOException {
        JsonToken jsonTokenMo4741y0 = mo4741y0();
        JsonToken jsonToken = JsonToken.NUMBER;
        if (jsonTokenMo4741y0 != jsonToken && jsonTokenMo4741y0 != JsonToken.STRING) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + jsonTokenMo4741y0 + m108203n0());
        }
        int iMo108023l = ((C26943m) m108207N0()).mo108023l();
        m108208O0();
        int i11 = this.f101449S;
        if (i11 > 0) {
            int[] iArr = this.f101451U;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
        }
        return iMo108023l;
    }

    @Override // p052bx.C3031a
    /* renamed from: r0 */
    public long mo4733r0() throws IOException {
        JsonToken jsonTokenMo4741y0 = mo4741y0();
        JsonToken jsonToken = JsonToken.NUMBER;
        if (jsonTokenMo4741y0 != jsonToken && jsonTokenMo4741y0 != JsonToken.STRING) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + jsonTokenMo4741y0 + m108203n0());
        }
        long jMo108024s = ((C26943m) m108207N0()).mo108024s();
        m108208O0();
        int i11 = this.f101449S;
        if (i11 > 0) {
            int[] iArr = this.f101451U;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
        }
        return jMo108024s;
    }

    @Override // p052bx.C3031a
    /* renamed from: w0 */
    public String mo4739w0() throws IOException {
        JsonToken jsonTokenMo4741y0 = mo4741y0();
        JsonToken jsonToken = JsonToken.STRING;
        if (jsonTokenMo4741y0 != jsonToken && jsonTokenMo4741y0 != JsonToken.NUMBER) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + jsonTokenMo4741y0 + m108203n0());
        }
        String strMo108027w = ((C26943m) m108208O0()).mo108027w();
        int i11 = this.f101449S;
        if (i11 > 0) {
            int[] iArr = this.f101451U;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
        }
        return strMo108027w;
    }
}
