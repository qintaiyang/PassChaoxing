package com.squareup.moshi;

import com.squareup.moshi.JsonReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import okio.BufferedSource;
import okio.C38223l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.squareup.moshi.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C30160n extends JsonReader {

    /* renamed from: i */
    public static final Object f114709i = new Object();

    /* renamed from: h */
    public Object[] f114710h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.n$a */
    public static final class a implements Iterator<Object>, Cloneable {

        /* renamed from: a */
        public final JsonReader.Token f114711a;

        /* renamed from: b */
        public final Object[] f114712b;

        /* renamed from: c */
        public int f114713c;

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public a clone() {
            return new a(this.f114711a, this.f114712b, this.f114713c);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f114713c < this.f114712b.length;
        }

        @Override // java.util.Iterator
        public Object next() {
            Object[] objArr = this.f114712b;
            int i11 = this.f114713c;
            this.f114713c = i11 + 1;
            return objArr[i11];
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        public a(JsonReader.Token token, Object[] objArr, int i11) {
            this.f114711a = token;
            this.f114712b = objArr;
            this.f114713c = i11;
        }
    }

    public C30160n(Object obj) {
        int[] iArr = this.f114566b;
        int i11 = this.f114565a;
        iArr[i11] = 7;
        Object[] objArr = new Object[32];
        this.f114710h = objArr;
        this.f114565a = i11 + 1;
        objArr[i11] = obj;
    }

    @Override // com.squareup.moshi.JsonReader
    /* renamed from: A0 */
    public void mo121970A0() throws IOException {
        if (!this.f114570f) {
            this.f114710h[this.f114565a - 1] = ((Map.Entry) m122089H0(Map.Entry.class, JsonReader.Token.NAME)).getValue();
            this.f114567c[this.f114565a - 2] = "null";
            return;
        }
        JsonReader.Token tokenMo121989q0 = mo121989q0();
        mo121983l0();
        throw new JsonDataException("Cannot skip unexpected " + tokenMo121989q0 + " at " + getPath());
    }

    @Override // com.squareup.moshi.JsonReader
    /* renamed from: B0 */
    public void mo121971B0() throws IOException {
        if (this.f114570f) {
            throw new JsonDataException("Cannot skip unexpected " + mo121989q0() + " at " + getPath());
        }
        int i11 = this.f114565a;
        if (i11 > 1) {
            this.f114567c[i11 - 2] = "null";
        }
        Object obj = i11 != 0 ? this.f114710h[i11 - 1] : null;
        if (obj instanceof a) {
            throw new JsonDataException("Expected a value but was " + mo121989q0() + " at path " + getPath());
        }
        if (obj instanceof Map.Entry) {
            Object[] objArr = this.f114710h;
            objArr[i11 - 1] = ((Map.Entry) objArr[i11 - 1]).getValue();
        } else {
            if (i11 > 0) {
                m122088G0();
                return;
            }
            throw new JsonDataException("Expected a value but was " + mo121989q0() + " at path " + getPath());
        }
    }

    @Override // com.squareup.moshi.JsonReader
    /* renamed from: D */
    public boolean mo121973D() throws IOException {
        Boolean bool = (Boolean) m122089H0(Boolean.class, JsonReader.Token.BOOLEAN);
        m122088G0();
        return bool.booleanValue();
    }

    /* renamed from: F0 */
    public final void m122087F0(Object obj) {
        int i11 = this.f114565a;
        if (i11 == this.f114710h.length) {
            if (i11 == 256) {
                throw new JsonDataException("Nesting too deep at " + getPath());
            }
            int[] iArr = this.f114566b;
            this.f114566b = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f114567c;
            this.f114567c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.f114568d;
            this.f114568d = Arrays.copyOf(iArr2, iArr2.length * 2);
            Object[] objArr = this.f114710h;
            this.f114710h = Arrays.copyOf(objArr, objArr.length * 2);
        }
        Object[] objArr2 = this.f114710h;
        int i12 = this.f114565a;
        this.f114565a = i12 + 1;
        objArr2[i12] = obj;
    }

    /* renamed from: G0 */
    public final void m122088G0() {
        int i11 = this.f114565a;
        int i12 = i11 - 1;
        this.f114565a = i12;
        Object[] objArr = this.f114710h;
        objArr[i12] = null;
        this.f114566b[i12] = 0;
        if (i12 > 0) {
            int[] iArr = this.f114568d;
            int i13 = i11 - 2;
            iArr[i13] = iArr[i13] + 1;
            Object obj = objArr[i11 - 2];
            if (obj instanceof Iterator) {
                Iterator it = (Iterator) obj;
                if (it.hasNext()) {
                    m122087F0(it.next());
                }
            }
        }
    }

    @Nullable
    /* renamed from: H0 */
    public final <T> T m122089H0(Class<T> cls, JsonReader.Token token) throws IOException {
        int i11 = this.f114565a;
        Object obj = i11 != 0 ? this.f114710h[i11 - 1] : null;
        if (cls.isInstance(obj)) {
            return cls.cast(obj);
        }
        if (obj == null && token == JsonReader.Token.NULL) {
            return null;
        }
        if (obj == f114709i) {
            throw new IllegalStateException("JsonReader is closed");
        }
        throw m121975E0(obj, token);
    }

    @Override // com.squareup.moshi.JsonReader
    /* renamed from: c0 */
    public double mo121976c0() throws IOException, NumberFormatException {
        double dDoubleValue;
        JsonReader.Token token = JsonReader.Token.NUMBER;
        Object objM122089H0 = m122089H0(Object.class, token);
        if (objM122089H0 instanceof Number) {
            dDoubleValue = ((Number) objM122089H0).doubleValue();
        } else {
            if (!(objM122089H0 instanceof String)) {
                throw m121975E0(objM122089H0, token);
            }
            try {
                dDoubleValue = Double.parseDouble((String) objM122089H0);
            } catch (NumberFormatException unused) {
                throw m121975E0(objM122089H0, JsonReader.Token.NUMBER);
            }
        }
        if (this.f114569e || !(Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue))) {
            m122088G0();
            return dDoubleValue;
        }
        throw new JsonEncodingException("JSON forbids NaN and infinities: " + dDoubleValue + " at path " + getPath());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Arrays.fill(this.f114710h, 0, this.f114565a, (Object) null);
        this.f114710h[0] = f114709i;
        this.f114566b[0] = 8;
        this.f114565a = 1;
    }

    @Override // com.squareup.moshi.JsonReader
    /* renamed from: f0 */
    public int mo121977f0() throws IOException, NumberFormatException {
        int iIntValueExact;
        JsonReader.Token token = JsonReader.Token.NUMBER;
        Object objM122089H0 = m122089H0(Object.class, token);
        if (objM122089H0 instanceof Number) {
            iIntValueExact = ((Number) objM122089H0).intValue();
        } else {
            if (!(objM122089H0 instanceof String)) {
                throw m121975E0(objM122089H0, token);
            }
            try {
                try {
                    iIntValueExact = Integer.parseInt((String) objM122089H0);
                } catch (NumberFormatException unused) {
                    throw m121975E0(objM122089H0, JsonReader.Token.NUMBER);
                }
            } catch (NumberFormatException unused2) {
                iIntValueExact = new BigDecimal((String) objM122089H0).intValueExact();
            }
        }
        m122088G0();
        return iIntValueExact;
    }

    @Override // com.squareup.moshi.JsonReader
    /* renamed from: g */
    public void mo121978g() throws IOException {
        List list = (List) m122089H0(List.class, JsonReader.Token.BEGIN_ARRAY);
        a aVar = new a(JsonReader.Token.END_ARRAY, list.toArray(new Object[list.size()]), 0);
        Object[] objArr = this.f114710h;
        int i11 = this.f114565a;
        objArr[i11 - 1] = aVar;
        this.f114566b[i11 - 1] = 1;
        this.f114568d[i11 - 1] = 0;
        if (aVar.hasNext()) {
            m122087F0(aVar.next());
        }
    }

    @Override // com.squareup.moshi.JsonReader
    /* renamed from: h */
    public void mo121979h() throws IOException {
        Map map = (Map) m122089H0(Map.class, JsonReader.Token.BEGIN_OBJECT);
        a aVar = new a(JsonReader.Token.END_OBJECT, map.entrySet().toArray(new Object[map.size()]), 0);
        Object[] objArr = this.f114710h;
        int i11 = this.f114565a;
        objArr[i11 - 1] = aVar;
        this.f114566b[i11 - 1] = 3;
        if (aVar.hasNext()) {
            m122087F0(aVar.next());
        }
    }

    @Override // com.squareup.moshi.JsonReader
    /* renamed from: i */
    public void mo121980i() throws IOException {
        JsonReader.Token token = JsonReader.Token.END_ARRAY;
        a aVar = (a) m122089H0(a.class, token);
        if (aVar.f114711a != token || aVar.hasNext()) {
            throw m121975E0(aVar, token);
        }
        m122088G0();
    }

    @Override // com.squareup.moshi.JsonReader
    /* renamed from: i0 */
    public long mo121981i0() throws IOException, NumberFormatException {
        long jLongValueExact;
        JsonReader.Token token = JsonReader.Token.NUMBER;
        Object objM122089H0 = m122089H0(Object.class, token);
        if (objM122089H0 instanceof Number) {
            jLongValueExact = ((Number) objM122089H0).longValue();
        } else {
            if (!(objM122089H0 instanceof String)) {
                throw m121975E0(objM122089H0, token);
            }
            try {
                try {
                    jLongValueExact = Long.parseLong((String) objM122089H0);
                } catch (NumberFormatException unused) {
                    throw m121975E0(objM122089H0, JsonReader.Token.NUMBER);
                }
            } catch (NumberFormatException unused2) {
                jLongValueExact = new BigDecimal((String) objM122089H0).longValueExact();
            }
        }
        m122088G0();
        return jLongValueExact;
    }

    @Override // com.squareup.moshi.JsonReader
    /* renamed from: j */
    public void mo121982j() throws IOException {
        JsonReader.Token token = JsonReader.Token.END_OBJECT;
        a aVar = (a) m122089H0(a.class, token);
        if (aVar.f114711a != token || aVar.hasNext()) {
            throw m121975E0(aVar, token);
        }
        this.f114567c[this.f114565a - 1] = null;
        m122088G0();
    }

    @Override // com.squareup.moshi.JsonReader
    /* renamed from: l0 */
    public String mo121983l0() throws IOException {
        Map.Entry<?, ?> entry = (Map.Entry) m122089H0(Map.Entry.class, JsonReader.Token.NAME);
        String strM122090I0 = m122090I0(entry);
        this.f114710h[this.f114565a - 1] = entry.getValue();
        this.f114567c[this.f114565a - 2] = strM122090I0;
        return strM122090I0;
    }

    @Override // com.squareup.moshi.JsonReader
    @Nullable
    /* renamed from: m0 */
    public <T> T mo121984m0() throws IOException {
        m122089H0(Void.class, JsonReader.Token.NULL);
        m122088G0();
        return null;
    }

    @Override // com.squareup.moshi.JsonReader
    /* renamed from: o0 */
    public String mo121986o0() throws IOException {
        int i11 = this.f114565a;
        Object obj = i11 != 0 ? this.f114710h[i11 - 1] : null;
        if (obj instanceof String) {
            m122088G0();
            return (String) obj;
        }
        if (obj instanceof Number) {
            m122088G0();
            return obj.toString();
        }
        if (obj == f114709i) {
            throw new IllegalStateException("JsonReader is closed");
        }
        throw m121975E0(obj, JsonReader.Token.STRING);
    }

    @Override // com.squareup.moshi.JsonReader
    /* renamed from: q */
    public boolean mo121988q() throws IOException {
        int i11 = this.f114565a;
        if (i11 == 0) {
            return false;
        }
        Object obj = this.f114710h[i11 - 1];
        return !(obj instanceof Iterator) || ((Iterator) obj).hasNext();
    }

    @Override // com.squareup.moshi.JsonReader
    /* renamed from: q0 */
    public JsonReader.Token mo121989q0() throws IOException {
        int i11 = this.f114565a;
        if (i11 == 0) {
            return JsonReader.Token.END_DOCUMENT;
        }
        Object obj = this.f114710h[i11 - 1];
        if (obj instanceof a) {
            return ((a) obj).f114711a;
        }
        if (obj instanceof List) {
            return JsonReader.Token.BEGIN_ARRAY;
        }
        if (obj instanceof Map) {
            return JsonReader.Token.BEGIN_OBJECT;
        }
        if (obj instanceof Map.Entry) {
            return JsonReader.Token.NAME;
        }
        if (obj instanceof String) {
            return JsonReader.Token.STRING;
        }
        if (obj instanceof Boolean) {
            return JsonReader.Token.BOOLEAN;
        }
        if (obj instanceof Number) {
            return JsonReader.Token.NUMBER;
        }
        if (obj == null) {
            return JsonReader.Token.NULL;
        }
        if (obj == f114709i) {
            throw new IllegalStateException("JsonReader is closed");
        }
        throw m121975E0(obj, "a JSON value");
    }

    @Override // com.squareup.moshi.JsonReader
    /* renamed from: r0 */
    public JsonReader mo121990r0() {
        return new C30160n(this);
    }

    @Override // com.squareup.moshi.JsonReader
    /* renamed from: v0 */
    public int mo121995v0(JsonReader.C30138b c30138b) throws IOException {
        Map.Entry<?, ?> entry = (Map.Entry) m122089H0(Map.Entry.class, JsonReader.Token.NAME);
        String strM122090I0 = m122090I0(entry);
        int length = c30138b.f114573a.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (c30138b.f114573a[i11].equals(strM122090I0)) {
                this.f114710h[this.f114565a - 1] = entry.getValue();
                this.f114567c[this.f114565a - 2] = strM122090I0;
                return i11;
            }
        }
        return -1;
    }

    @Override // com.squareup.moshi.JsonReader
    /* renamed from: w0 */
    public int mo121996w0(JsonReader.C30138b c30138b) throws IOException {
        int i11 = this.f114565a;
        Object obj = i11 != 0 ? this.f114710h[i11 - 1] : null;
        if (!(obj instanceof String)) {
            if (obj != f114709i) {
                return -1;
            }
            throw new IllegalStateException("JsonReader is closed");
        }
        String str = (String) obj;
        int length = c30138b.f114573a.length;
        for (int i12 = 0; i12 < length; i12++) {
            if (c30138b.f114573a[i12].equals(str)) {
                m122088G0();
                return i12;
            }
        }
        return -1;
    }

    /* renamed from: I0 */
    public final String m122090I0(Map.Entry<?, ?> entry) {
        Object key = entry.getKey();
        if (key instanceof String) {
            return (String) key;
        }
        throw m121975E0(key, JsonReader.Token.NAME);
    }

    @Override // com.squareup.moshi.JsonReader
    /* renamed from: n0 */
    public BufferedSource mo121985n0() throws IOException {
        Object objM121993u0 = m121993u0();
        C38223l c38223l = new C38223l();
        AbstractC30163q abstractC30163qM122097n0 = AbstractC30163q.m122097n0(c38223l);
        try {
            abstractC30163qM122097n0.m122103i0(objM121993u0);
            abstractC30163qM122097n0.close();
            return c38223l;
        } catch (Throwable th2) {
            if (abstractC30163qM122097n0 != null) {
                try {
                    abstractC30163qM122097n0.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    @Override // com.squareup.moshi.JsonReader
    /* renamed from: s0 */
    public void mo121991s0() throws IOException {
        if (mo121988q()) {
            m122087F0(mo121983l0());
        }
    }

    public C30160n(C30160n c30160n) {
        super(c30160n);
        this.f114710h = (Object[]) c30160n.f114710h.clone();
        for (int i11 = 0; i11 < this.f114565a; i11++) {
            Object[] objArr = this.f114710h;
            Object obj = objArr[i11];
            if (obj instanceof a) {
                objArr[i11] = ((a) obj).clone();
            }
        }
    }
}
