package p282n0;

import com.alibaba.fastjson.C3226l;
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
public class C6256a implements Closeable {

    /* renamed from: a */
    public final JSONReader f19217a;

    /* renamed from: b */
    public final C6265j f19218b;

    /* renamed from: c */
    public final C6259d f19219c;

    /* renamed from: d */
    public Object f19220d;

    public C6256a(String str) {
        this(JSONReader.m6709A1(str), C6265j.f19263g);
        this.f19220d = str;
    }

    /* renamed from: a */
    public final void m20792a(int i9) {
        char c10;
        if (i9 == 6) {
            if (this.f19217a.mo6845m1('t', 'r', 'u', 'e')) {
                throw new JSONException("syntax error, expect true, actual " + this.f19217a.m6844m0());
            }
            return;
        }
        if (i9 == 7) {
            if (this.f19217a.mo6849n1('f', 'a', 'l', 's', 'e')) {
                throw new JSONException("syntax error, expect false, actual " + this.f19217a.m6844m0());
            }
            return;
        }
        if (i9 == 8) {
            if (this.f19217a.mo6857p1()) {
                throw new JSONException("syntax error, expect false, actual " + this.f19217a.m6844m0());
            }
            return;
        }
        if (i9 == 21) {
            if (this.f19217a.mo6868s1()) {
                throw new JSONException("syntax error, expect set, actual " + this.f19217a.m6844m0());
            }
            return;
        }
        if (i9 != 25) {
            switch (i9) {
                case 10:
                    c10 = '(';
                    break;
                case 11:
                    c10 = ')';
                    break;
                case 12:
                    c10 = '{';
                    break;
                case 13:
                    c10 = '}';
                    break;
                case 14:
                    c10 = '[';
                    break;
                case 15:
                    c10 = ']';
                    break;
                case 16:
                    c10 = ',';
                    break;
                case 17:
                    c10 = ':';
                    break;
                default:
                    throw new JSONException("not support accept token " + C3226l.m6539a(i9));
            }
        } else {
            c10 = '.';
        }
        if (this.f19217a.mo6837k1(c10)) {
            throw new JSONException("syntax error, expect " + C3226l.m6539a(i9) + ", actual " + this.f19217a.m6844m0());
        }
    }

    /* renamed from: D */
    public Object m20791D() {
        return this.f19217a.mo6801Z1();
    }

    /* renamed from: b */
    public void m20793b(Feature feature, boolean z9) {
        this.f19219c.m20819i(feature, z9);
    }

    @Deprecated
    /* renamed from: c0 */
    public Object m20794c0(Object obj) {
        return this.f19217a.mo6801Z1();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f19217a.close();
    }

    /* renamed from: f0 */
    public <T> List<T> m20795f0(Class<T> cls) {
        return this.f19217a.mo6809b2(cls);
    }

    /* renamed from: g */
    public C6265j m20796g() {
        return this.f19218b;
    }

    /* renamed from: h */
    public String m20797h() {
        Object obj = this.f19220d;
        return obj instanceof char[] ? new String((char[]) obj) : obj.toString();
    }

    /* renamed from: i */
    public InterfaceC6257b m20798i() {
        return this.f19219c;
    }

    /* renamed from: i0 */
    public void m20799i0(Class<?> cls, Collection collection) {
        this.f19217a.m6812c2(collection, cls);
    }

    /* renamed from: j */
    public JSONReader m20800j() {
        return this.f19217a;
    }

    /* renamed from: l0 */
    public void m20801l0(Type type, Collection collection) {
        this.f19217a.m6812c2(collection, type);
    }

    /* renamed from: m0 */
    public final void m20802m0(Collection collection) {
        this.f19217a.m6812c2(collection, Object.class);
    }

    /* renamed from: n0 */
    public Object[] m20803n0(Type[] typeArr) {
        return this.f19217a.m6818e2(typeArr);
    }

    /* renamed from: o0 */
    public JSONObject m20804o0() {
        if (this.f19217a.mo6857p1()) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(this.f19219c.m20821k());
        this.f19217a.m6795X1(jSONObject, 0L);
        return jSONObject;
    }

    /* renamed from: p */
    public void m20805p(Object obj) {
        this.f19217a.m6759H0(obj);
    }

    /* renamed from: p0 */
    public <T> T m20806p0(Class<T> cls) {
        return (T) this.f19217a.mo6783T1(cls);
    }

    @Deprecated
    /* renamed from: q */
    public void m20807q(Object obj) {
        this.f19217a.m6759H0(obj);
    }

    /* renamed from: q0 */
    public <T> T m20808q0(Type type) {
        return (T) this.f19217a.mo6786U1(type);
    }

    /* renamed from: r0 */
    public void m20809r0(Object obj) {
        this.f19217a.m6810b3(obj, new JSONReader.Feature[0]);
    }

    /* renamed from: v */
    public boolean m20810v(Feature feature) {
        return this.f19219c.m20820j(feature);
    }

    public C6256a(Object obj, InterfaceC6257b interfaceC6257b, C6265j c6265j) {
        this.f19219c = (C6259d) interfaceC6257b;
        this.f19217a = interfaceC6257b.mo20814d();
        this.f19218b = c6265j;
        this.f19220d = obj;
    }

    public C6256a(String str, C6265j c6265j) {
        this(JSONReader.m6709A1(str), c6265j);
    }

    public C6256a(JSONReader jSONReader, C6265j c6265j) {
        this.f19217a = jSONReader;
        this.f19218b = c6265j;
        this.f19219c = new C6259d(jSONReader);
    }
}
