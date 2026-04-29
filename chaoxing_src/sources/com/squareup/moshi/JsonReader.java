package com.squareup.moshi;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.CheckReturnValue;
import javax.annotation.Nullable;
import okio.BufferedSource;
import okio.ByteString;
import okio.C38223l;
import okio.C38245v0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class JsonReader implements Closeable {

    /* renamed from: a */
    public int f114565a;

    /* renamed from: b */
    public int[] f114566b;

    /* renamed from: c */
    public String[] f114567c;

    /* renamed from: d */
    public int[] f114568d;

    /* renamed from: e */
    public boolean f114569e;

    /* renamed from: f */
    public boolean f114570f;

    /* renamed from: g */
    public Map<Class<?>, Object> f114571g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Token {
        BEGIN_ARRAY,
        END_ARRAY,
        BEGIN_OBJECT,
        END_OBJECT,
        NAME,
        STRING,
        NUMBER,
        BOOLEAN,
        NULL,
        END_DOCUMENT
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.JsonReader$b */
    public static final class C30138b {

        /* renamed from: a */
        public final String[] f114573a;

        /* renamed from: b */
        public final C38245v0 f114574b;

        @CheckReturnValue
        /* renamed from: a */
        public static C30138b m122000a(String... strArr) {
            try {
                ByteString[] byteStringArr = new ByteString[strArr.length];
                C38223l c38223l = new C38223l();
                for (int i11 = 0; i11 < strArr.length; i11++) {
                    C30159m.m122066L0(c38223l, strArr[i11]);
                    c38223l.readByte();
                    byteStringArr[i11] = c38223l.mo157139I();
                }
                return new C30138b((String[]) strArr.clone(), C38245v0.m157841n(byteStringArr));
            } catch (IOException e11) {
                throw new AssertionError(e11);
            }
        }

        /* renamed from: b */
        public List<String> m122001b() {
            return Collections.unmodifiableList(Arrays.asList(this.f114573a));
        }

        public C30138b(String[] strArr, C38245v0 c38245v0) {
            this.f114573a = strArr;
            this.f114574b = c38245v0;
        }
    }

    public JsonReader() {
        this.f114566b = new int[32];
        this.f114567c = new String[32];
        this.f114568d = new int[32];
    }

    /* renamed from: A0 */
    public abstract void mo121970A0() throws IOException;

    /* renamed from: B0 */
    public abstract void mo121971B0() throws IOException;

    /* renamed from: D */
    public abstract boolean mo121973D() throws IOException;

    /* renamed from: c0 */
    public abstract double mo121976c0() throws IOException;

    /* renamed from: f0 */
    public abstract int mo121977f0() throws IOException;

    /* renamed from: g */
    public abstract void mo121978g() throws IOException;

    /* renamed from: h */
    public abstract void mo121979h() throws IOException;

    /* renamed from: i */
    public abstract void mo121980i() throws IOException;

    /* renamed from: i0 */
    public abstract long mo121981i0() throws IOException;

    /* renamed from: j */
    public abstract void mo121982j() throws IOException;

    @CheckReturnValue
    /* renamed from: l0 */
    public abstract String mo121983l0() throws IOException;

    @Nullable
    /* renamed from: m0 */
    public abstract <T> T mo121984m0() throws IOException;

    /* renamed from: n0 */
    public abstract BufferedSource mo121985n0() throws IOException;

    /* renamed from: o0 */
    public abstract String mo121986o0() throws IOException;

    @CheckReturnValue
    /* renamed from: q */
    public abstract boolean mo121988q() throws IOException;

    @CheckReturnValue
    /* renamed from: q0 */
    public abstract Token mo121989q0() throws IOException;

    @CheckReturnValue
    /* renamed from: r0 */
    public abstract JsonReader mo121990r0();

    /* renamed from: s0 */
    public abstract void mo121991s0() throws IOException;

    @CheckReturnValue
    /* renamed from: v0 */
    public abstract int mo121995v0(C30138b c30138b) throws IOException;

    @CheckReturnValue
    /* renamed from: w0 */
    public abstract int mo121996w0(C30138b c30138b) throws IOException;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.JsonReader$a */
    public static /* synthetic */ class C30137a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f114572a;

        static {
            int[] iArr = new int[Token.values().length];
            f114572a = iArr;
            try {
                iArr[Token.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f114572a[Token.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f114572a[Token.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f114572a[Token.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f114572a[Token.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f114572a[Token.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    @CheckReturnValue
    /* renamed from: p0 */
    public static JsonReader m121969p0(BufferedSource bufferedSource) {
        return new C30158l(bufferedSource);
    }

    /* renamed from: C0 */
    public final JsonEncodingException m121972C0(String str) throws JsonEncodingException {
        throw new JsonEncodingException(str + " at path " + getPath());
    }

    @CheckReturnValue
    @Nullable
    /* renamed from: D0 */
    public final <T> T m121974D0(Class<T> cls) {
        Map<Class<?>, Object> map = this.f114571g;
        if (map == null) {
            return null;
        }
        return (T) map.get(cls);
    }

    /* renamed from: E0 */
    public final JsonDataException m121975E0(@Nullable Object obj, Object obj2) {
        if (obj == null) {
            return new JsonDataException("Expected " + obj2 + " but was null at path " + getPath());
        }
        return new JsonDataException("Expected " + obj2 + " but was " + obj + ", a " + obj.getClass().getName() + ", at path " + getPath());
    }

    @CheckReturnValue
    public final String getPath() {
        return C30157k.m122049a(this.f114565a, this.f114566b, this.f114567c, this.f114568d);
    }

    @CheckReturnValue
    /* renamed from: p */
    public final boolean m121987p() {
        return this.f114570f;
    }

    /* renamed from: t0 */
    public final void m121992t0(int i11) {
        int i12 = this.f114565a;
        int[] iArr = this.f114566b;
        if (i12 == iArr.length) {
            if (i12 == 256) {
                throw new JsonDataException("Nesting too deep at " + getPath());
            }
            this.f114566b = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f114567c;
            this.f114567c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.f114568d;
            this.f114568d = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f114566b;
        int i13 = this.f114565a;
        this.f114565a = i13 + 1;
        iArr3[i13] = i11;
    }

    @Nullable
    /* renamed from: u0 */
    public final Object m121993u0() throws IOException {
        switch (C30137a.f114572a[mo121989q0().ordinal()]) {
            case 1:
                ArrayList arrayList = new ArrayList();
                mo121978g();
                while (mo121988q()) {
                    arrayList.add(m121993u0());
                }
                mo121980i();
                return arrayList;
            case 2:
                LinkedHashTreeMap linkedHashTreeMap = new LinkedHashTreeMap();
                mo121979h();
                while (mo121988q()) {
                    String strMo121983l0 = mo121983l0();
                    Object objM121993u0 = m121993u0();
                    Object objPut = linkedHashTreeMap.put(strMo121983l0, objM121993u0);
                    if (objPut != null) {
                        throw new JsonDataException("Map key '" + strMo121983l0 + "' has multiple values at path " + getPath() + ": " + objPut + " and " + objM121993u0);
                    }
                }
                mo121982j();
                return linkedHashTreeMap;
            case 3:
                return mo121986o0();
            case 4:
                return Double.valueOf(mo121976c0());
            case 5:
                return Boolean.valueOf(mo121973D());
            case 6:
                return mo121984m0();
            default:
                throw new IllegalStateException("Expected a value but was " + mo121989q0() + " at path " + getPath());
        }
    }

    @CheckReturnValue
    /* renamed from: v */
    public final boolean m121994v() {
        return this.f114569e;
    }

    /* renamed from: x0 */
    public final void m121997x0(boolean z11) {
        this.f114570f = z11;
    }

    /* renamed from: y0 */
    public final void m121998y0(boolean z11) {
        this.f114569e = z11;
    }

    /* renamed from: z0 */
    public final <T> void m121999z0(Class<T> cls, T t11) {
        if (cls.isAssignableFrom(t11.getClass())) {
            if (this.f114571g == null) {
                this.f114571g = new LinkedHashMap();
            }
            this.f114571g.put(cls, t11);
        } else {
            throw new IllegalArgumentException("Tag value must be of type " + cls.getName());
        }
    }

    public JsonReader(JsonReader jsonReader) {
        this.f114565a = jsonReader.f114565a;
        this.f114566b = (int[]) jsonReader.f114566b.clone();
        this.f114567c = (String[]) jsonReader.f114567c.clone();
        this.f114568d = (int[]) jsonReader.f114568d.clone();
        this.f114569e = jsonReader.f114569e;
        this.f114570f = jsonReader.f114570f;
    }
}
