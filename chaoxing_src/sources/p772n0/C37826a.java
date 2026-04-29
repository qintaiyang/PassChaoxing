package p772n0;

import com.alibaba.fastjson.C3751l;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson2.JSONReader;
import java.io.Closeable;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n0.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C37826a implements Closeable {

    /* renamed from: a */
    public final JSONReader f139656a;

    /* renamed from: b */
    public final C37835j f139657b;

    /* renamed from: c */
    public final C37829d f139658c;

    /* renamed from: d */
    public Object f139659d;

    public C37826a(String str) {
        this(JSONReader.m9991A1(str), C37835j.f139702g);
        this.f139659d = str;
    }

    /* renamed from: a */
    public final void m155591a(int i11) {
        char c11;
        if (i11 == 6) {
            if (this.f139656a.mo10127m1('t', 'r', 'u', 'e')) {
                throw new JSONException("syntax error, expect true, actual " + this.f139656a.m10126m0());
            }
            return;
        }
        if (i11 == 7) {
            if (this.f139656a.mo10131n1('f', 'a', 'l', 's', 'e')) {
                throw new JSONException("syntax error, expect false, actual " + this.f139656a.m10126m0());
            }
            return;
        }
        if (i11 == 8) {
            if (this.f139656a.mo10139p1()) {
                throw new JSONException("syntax error, expect false, actual " + this.f139656a.m10126m0());
            }
            return;
        }
        if (i11 == 21) {
            if (this.f139656a.mo10150s1()) {
                throw new JSONException("syntax error, expect set, actual " + this.f139656a.m10126m0());
            }
            return;
        }
        if (i11 != 25) {
            switch (i11) {
                case 10:
                    c11 = '(';
                    break;
                case 11:
                    c11 = ')';
                    break;
                case 12:
                    c11 = '{';
                    break;
                case 13:
                    c11 = '}';
                    break;
                case 14:
                    c11 = '[';
                    break;
                case 15:
                    c11 = ']';
                    break;
                case 16:
                    c11 = ',';
                    break;
                case 17:
                    c11 = ':';
                    break;
                default:
                    throw new JSONException("not support accept token " + C3751l.m9827a(i11));
            }
        } else {
            c11 = '.';
        }
        if (this.f139656a.mo10119k1(c11)) {
            throw new JSONException("syntax error, expect " + C3751l.m9827a(i11) + ", actual " + this.f139656a.m10126m0());
        }
    }

    /* renamed from: D */
    public Object m155590D() {
        return this.f139656a.mo10083Z1();
    }

    /* renamed from: b */
    public void m155592b(Feature feature, boolean z11) {
        this.f139658c.m155618i(feature, z11);
    }

    @Deprecated
    /* renamed from: c0 */
    public Object m155593c0(Object obj) {
        return this.f139656a.mo10083Z1();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f139656a.close();
    }

    /* renamed from: f0 */
    public <T> List<T> m155594f0(Class<T> cls) {
        return this.f139656a.mo10091b2(cls);
    }

    /* renamed from: g */
    public C37835j m155595g() {
        return this.f139657b;
    }

    /* renamed from: h */
    public String m155596h() {
        Object obj = this.f139659d;
        return obj instanceof char[] ? new String((char[]) obj) : obj.toString();
    }

    /* renamed from: i */
    public InterfaceC37827b m155597i() {
        return this.f139658c;
    }

    /* renamed from: i0 */
    public void m155598i0(Class<?> cls, Collection collection) {
        this.f139656a.m10094c2(collection, cls);
    }

    /* renamed from: j */
    public JSONReader m155599j() {
        return this.f139656a;
    }

    /* renamed from: l0 */
    public void m155600l0(Type type, Collection collection) {
        this.f139656a.m10094c2(collection, type);
    }

    /* renamed from: m0 */
    public final void m155601m0(Collection collection) {
        this.f139656a.m10094c2(collection, Object.class);
    }

    /* renamed from: n0 */
    public Object[] m155602n0(Type[] typeArr) {
        return this.f139656a.m10100e2(typeArr);
    }

    /* renamed from: o0 */
    public JSONObject m155603o0() {
        if (this.f139656a.mo10139p1()) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(this.f139658c.m155620k());
        this.f139656a.m10077X1(jSONObject, 0L);
        return jSONObject;
    }

    /* renamed from: p */
    public void m155604p(Object obj) {
        this.f139656a.m10041H0(obj);
    }

    /* renamed from: p0 */
    public <T> T m155605p0(Class<T> cls) {
        return (T) this.f139656a.mo10065T1(cls);
    }

    @Deprecated
    /* renamed from: q */
    public void m155606q(Object obj) {
        this.f139656a.m10041H0(obj);
    }

    /* renamed from: q0 */
    public <T> T m155607q0(Type type) {
        return (T) this.f139656a.mo10068U1(type);
    }

    /* renamed from: r0 */
    public void m155608r0(Object obj) {
        this.f139656a.m10092b3(obj, new JSONReader.Feature[0]);
    }

    /* renamed from: v */
    public boolean m155609v(Feature feature) {
        return this.f139658c.m155619j(feature);
    }

    public C37826a(Object obj, InterfaceC37827b interfaceC37827b, C37835j c37835j) {
        this.f139658c = (C37829d) interfaceC37827b;
        this.f139656a = interfaceC37827b.mo155613d();
        this.f139657b = c37835j;
        this.f139659d = obj;
    }

    public C37826a(String str, C37835j c37835j) {
        this(JSONReader.m9991A1(str), c37835j);
    }

    public C37826a(JSONReader jSONReader, C37835j c37835j) {
        this.f139656a = jSONReader;
        this.f139657b = c37835j;
        this.f139658c = new C37829d(jSONReader);
    }
}
