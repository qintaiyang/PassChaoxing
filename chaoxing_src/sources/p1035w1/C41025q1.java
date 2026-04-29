package p1035w1;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C4271s0;
import java.lang.reflect.Field;
import java.lang.reflect.Type;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.q1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C41025q1<T> extends AbstractC40927e<T> {

    /* renamed from: t */
    public final Type f149141t;

    /* renamed from: u */
    public final Class f149142u;

    /* renamed from: v */
    public InterfaceC41010o2 f149143v;

    public C41025q1(String str, Type type, int i11, long j11, String str2, String str3, Type type2, Class cls, Field field) {
        super(str, i11, j11, str2, str3, type2, cls, field, null);
        this.f149141t = type;
        if (type instanceof Class) {
            this.f149142u = (Class) type;
        } else {
            this.f149142u = C4271s0.m11195k(type);
        }
    }

    /* renamed from: R */
    public void m166136R(JSONWriter jSONWriter, boolean z11, Object[] objArr) {
        Class<?> cls;
        boolean z12;
        String strM10257Z0;
        String strM10260a1;
        long jM10272f0 = jSONWriter.m10272f0();
        boolean z13 = (JSONWriter.Feature.ReferenceDetection.mask & jM10272f0) != 0;
        if (z11) {
            if (objArr.length == 0 && (jM10272f0 & JSONWriter.Feature.NotWriteEmptyArray.mask) != 0) {
                return;
            } else {
                m166061B(jSONWriter);
            }
        }
        if (z13 && (strM10260a1 = jSONWriter.m10260a1(this.f148900a, objArr)) != null) {
            jSONWriter.mo10298n2(strM10260a1);
            return;
        }
        Class<?> cls2 = null;
        if (!jSONWriter.mo10326w0()) {
            jSONWriter.mo10268d1();
            InterfaceC41010o2 interfaceC41010o2Mo166074e = null;
            for (int i11 = 0; i11 < objArr.length; i11++) {
                if (i11 != 0) {
                    jSONWriter.mo10327w1();
                }
                Object obj = objArr[i11];
                if (obj == null) {
                    jSONWriter.mo10277g2();
                } else {
                    Class<?> cls3 = obj.getClass();
                    if (cls3 != cls2) {
                        interfaceC41010o2Mo166074e = mo166074e(jSONWriter, cls3);
                        cls2 = cls3;
                    }
                    interfaceC41010o2Mo166074e.mo9794y(jSONWriter, obj);
                }
            }
            jSONWriter.mo10278h();
            return;
        }
        Class<?> cls4 = objArr.getClass();
        if (cls4 != this.f148902c) {
            jSONWriter.mo10325v2(C4271s0.m11196l(cls4));
        }
        int length = objArr.length;
        jSONWriter.mo10270e1(length);
        InterfaceC41010o2 interfaceC41010o2 = null;
        for (int i12 = 0; i12 < length; i12++) {
            Object obj2 = objArr[i12];
            if (obj2 == null) {
                jSONWriter.mo10277g2();
            } else {
                Class<?> cls5 = obj2.getClass();
                if (cls5 != cls2) {
                    boolean zM10329x0 = jSONWriter.m10329x0();
                    InterfaceC41010o2 interfaceC41010o2Mo166074e2 = mo166074e(jSONWriter, cls5);
                    if (zM10329x0) {
                        zM10329x0 = !C40917c7.m166019l(cls5);
                    }
                    z12 = zM10329x0;
                    interfaceC41010o2 = interfaceC41010o2Mo166074e2;
                    cls = cls5;
                } else {
                    cls = cls2;
                    z12 = z13;
                }
                if (!z12 || (strM10257Z0 = jSONWriter.m10257Z0(i12, obj2)) == null) {
                    interfaceC41010o2.mo9791m(jSONWriter, obj2, Integer.valueOf(i12), this.f149141t, this.f148903d);
                    if (z12) {
                        jSONWriter.m10253X0(obj2);
                    }
                } else {
                    jSONWriter.mo10298n2(strM10257Z0);
                    jSONWriter.m10253X0(obj2);
                }
                cls2 = cls;
            }
        }
        if (z13) {
            jSONWriter.m10253X0(objArr);
        }
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: a */
    public Object mo165991a(Object obj) {
        try {
            return this.f148907h.get(obj);
        } catch (IllegalAccessException | IllegalArgumentException e11) {
            throw new JSONException("field.get error, " + this.f148900a, e11);
        }
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: e */
    public InterfaceC41010o2 mo166074e(JSONWriter jSONWriter, Type type) {
        if (type != null && type != this.f149141t) {
            return jSONWriter.m10293m0(type, null);
        }
        InterfaceC41010o2 interfaceC41010o2 = this.f149143v;
        if (interfaceC41010o2 != null) {
            return interfaceC41010o2;
        }
        InterfaceC41010o2 interfaceC41010o2M10293m0 = jSONWriter.m10293m0(this.f149141t, this.f149142u);
        this.f149143v = interfaceC41010o2M10293m0;
        return interfaceC41010o2M10293m0;
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: h */
    public InterfaceC41010o2 mo166075h(JSONWriter jSONWriter, Class cls) {
        return cls == String[].class ? C41078w6.f149220d : jSONWriter.m10290l0(cls);
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: P */
    public void mo165990P(JSONWriter jSONWriter, T t11) {
        Object[] objArr = (Object[]) mo165991a(t11);
        if (objArr == null) {
            jSONWriter.mo10277g2();
        } else {
            m166136R(jSONWriter, false, objArr);
        }
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: q */
    public boolean mo165992q(JSONWriter jSONWriter, T t11) {
        Object[] objArr = (Object[]) mo165991a(t11);
        if (objArr == null) {
            if (((this.f148903d | jSONWriter.m10272f0()) & (JSONWriter.Feature.WriteNulls.mask | JSONWriter.Feature.NullAsDefaultValue.mask | JSONWriter.Feature.WriteNullListAsEmpty.mask)) != 0) {
                m166061B(jSONWriter);
                jSONWriter.mo10294m1();
                return true;
            }
            return false;
        }
        m166136R(jSONWriter, true, objArr);
        return true;
    }
}
