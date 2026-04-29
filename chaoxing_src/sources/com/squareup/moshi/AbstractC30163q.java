package com.squareup.moshi;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.CheckReturnValue;
import javax.annotation.Nullable;
import okio.BufferedSource;
import okio.InterfaceC38226m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.squareup.moshi.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC30163q implements Closeable, Flushable {

    /* renamed from: e */
    public String f114735e;

    /* renamed from: f */
    public boolean f114736f;

    /* renamed from: g */
    public boolean f114737g;

    /* renamed from: h */
    public boolean f114738h;

    /* renamed from: j */
    public Map<Class<?>, Object> f114740j;

    /* renamed from: a */
    public int f114731a = 0;

    /* renamed from: b */
    public int[] f114732b = new int[32];

    /* renamed from: c */
    public String[] f114733c = new String[32];

    /* renamed from: d */
    public int[] f114734d = new int[32];

    /* renamed from: i */
    public int f114739i = -1;

    /* renamed from: A0 */
    public abstract AbstractC30163q mo122067A0(@Nullable Number number) throws IOException;

    /* renamed from: B0 */
    public abstract AbstractC30163q mo122068B0(@Nullable String str) throws IOException;

    /* renamed from: D0 */
    public abstract AbstractC30163q mo122069D0(boolean z11) throws IOException;

    @CheckReturnValue
    /* renamed from: E0 */
    public abstract InterfaceC38226m mo122070E0() throws IOException;

    /* renamed from: g */
    public abstract AbstractC30163q mo122077g() throws IOException;

    /* renamed from: i */
    public abstract AbstractC30163q mo122078i() throws IOException;

    /* renamed from: l0 */
    public abstract AbstractC30163q mo122079l0(String str) throws IOException;

    /* renamed from: m0 */
    public abstract AbstractC30163q mo122080m0() throws IOException;

    /* renamed from: p */
    public abstract AbstractC30163q mo122081p() throws IOException;

    /* renamed from: v */
    public abstract AbstractC30163q mo122083v() throws IOException;

    /* renamed from: x0 */
    public abstract AbstractC30163q mo122084x0(double d11) throws IOException;

    /* renamed from: y0 */
    public abstract AbstractC30163q mo122085y0(long j11) throws IOException;

    /* renamed from: z0 */
    public abstract AbstractC30163q mo122086z0(@Nullable Boolean bool) throws IOException;

    @CheckReturnValue
    /* renamed from: n0 */
    public static AbstractC30163q m122097n0(InterfaceC38226m interfaceC38226m) {
        return new C30159m(interfaceC38226m);
    }

    /* renamed from: C0 */
    public final AbstractC30163q m122098C0(BufferedSource bufferedSource) throws IOException {
        if (this.f114738h) {
            throw new IllegalStateException("BufferedSource cannot be used as a map key in JSON at path " + getPath());
        }
        InterfaceC38226m interfaceC38226mMo122070E0 = mo122070E0();
        try {
            bufferedSource.mo157142N(interfaceC38226mMo122070E0);
            if (interfaceC38226mMo122070E0 != null) {
                interfaceC38226mMo122070E0.close();
            }
            return this;
        } catch (Throwable th2) {
            if (interfaceC38226mMo122070E0 != null) {
                try {
                    interfaceC38226mMo122070E0.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    @CheckReturnValue
    /* renamed from: D */
    public final String m122099D() {
        String str = this.f114735e;
        return str != null ? str : "";
    }

    @CheckReturnValue
    /* renamed from: c0 */
    public final boolean m122100c0() {
        return this.f114737g;
    }

    @CheckReturnValue
    /* renamed from: f0 */
    public final boolean m122101f0() {
        return this.f114736f;
    }

    @CheckReturnValue
    public final String getPath() {
        return C30157k.m122049a(this.f114731a, this.f114732b, this.f114733c, this.f114734d);
    }

    /* renamed from: i0 */
    public final AbstractC30163q m122103i0(@Nullable Object obj) throws IOException {
        if (obj instanceof Map) {
            mo122078i();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                Object key = entry.getKey();
                if (!(key instanceof String)) {
                    throw new IllegalArgumentException(key == null ? "Map keys must be non-null" : "Map keys must be of type String: " + key.getClass().getName());
                }
                mo122079l0((String) key);
                m122103i0(entry.getValue());
            }
            mo122083v();
            return this;
        }
        if (obj instanceof List) {
            mo122077g();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                m122103i0(it.next());
            }
            mo122081p();
            return this;
        }
        if (obj instanceof String) {
            mo122068B0((String) obj);
            return this;
        }
        if (obj instanceof Boolean) {
            mo122069D0(((Boolean) obj).booleanValue());
            return this;
        }
        if (obj instanceof Double) {
            mo122084x0(((Double) obj).doubleValue());
            return this;
        }
        if (obj instanceof Long) {
            mo122085y0(((Long) obj).longValue());
            return this;
        }
        if (obj instanceof Number) {
            mo122067A0((Number) obj);
            return this;
        }
        if (obj == null) {
            mo122080m0();
            return this;
        }
        throw new IllegalArgumentException("Unsupported type: " + obj.getClass().getName());
    }

    /* renamed from: j */
    public final boolean m122104j() {
        int i11 = this.f114731a;
        int[] iArr = this.f114732b;
        if (i11 != iArr.length) {
            return false;
        }
        if (i11 == 256) {
            throw new JsonDataException("Nesting too deep at " + getPath() + ": circular reference?");
        }
        this.f114732b = Arrays.copyOf(iArr, iArr.length * 2);
        String[] strArr = this.f114733c;
        this.f114733c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
        int[] iArr2 = this.f114734d;
        this.f114734d = Arrays.copyOf(iArr2, iArr2.length * 2);
        if (!(this instanceof C30162p)) {
            return true;
        }
        C30162p c30162p = (C30162p) this;
        Object[] objArr = c30162p.f114727k;
        c30162p.f114727k = Arrays.copyOf(objArr, objArr.length * 2);
        return true;
    }

    /* renamed from: o0 */
    public final int m122105o0() {
        int i11 = this.f114731a;
        if (i11 != 0) {
            return this.f114732b[i11 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* renamed from: q */
    public final void m122107q(int i11) {
        this.f114739i = i11;
    }

    /* renamed from: q0 */
    public final void m122108q0(int i11) {
        int[] iArr = this.f114732b;
        int i12 = this.f114731a;
        this.f114731a = i12 + 1;
        iArr[i12] = i11;
    }

    /* renamed from: r0 */
    public final void m122109r0(int i11) {
        this.f114732b[this.f114731a - 1] = i11;
    }

    /* renamed from: t0 */
    public final void m122110t0(boolean z11) {
        this.f114736f = z11;
    }

    /* renamed from: u0 */
    public final void m122111u0(boolean z11) {
        this.f114737g = z11;
    }

    @CheckReturnValue
    @Nullable
    /* renamed from: w0 */
    public final <T> T m122113w0(Class<T> cls) {
        Map<Class<?>, Object> map = this.f114740j;
        if (map == null) {
            return null;
        }
        return (T) map.get(cls);
    }

    @CheckReturnValue
    /* renamed from: h */
    public final int m122102h() {
        int iM122105o0 = m122105o0();
        if (iM122105o0 != 5 && iM122105o0 != 3 && iM122105o0 != 2 && iM122105o0 != 1) {
            throw new IllegalStateException("Nesting problem.");
        }
        int i11 = this.f114739i;
        this.f114739i = this.f114731a;
        return i11;
    }

    /* renamed from: p0 */
    public final void m122106p0() throws IOException {
        int iM122105o0 = m122105o0();
        if (iM122105o0 != 5 && iM122105o0 != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        this.f114738h = true;
    }

    /* renamed from: s0 */
    public void mo122082s0(String str) {
        if (str.isEmpty()) {
            str = null;
        }
        this.f114735e = str;
    }

    /* renamed from: v0 */
    public final <T> void m122112v0(Class<T> cls, T t11) {
        if (cls.isAssignableFrom(t11.getClass())) {
            if (this.f114740j == null) {
                this.f114740j = new LinkedHashMap();
            }
            this.f114740j.put(cls, t11);
        } else {
            throw new IllegalArgumentException("Tag value must be of type " + cls.getName());
        }
    }
}
