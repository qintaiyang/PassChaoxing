package p1035w1;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C4271s0;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.r1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C41033r1<T> extends AbstractC40927e<T> {

    /* renamed from: t */
    public final Type f149158t;

    /* renamed from: u */
    public final Class f149159u;

    /* renamed from: v */
    public InterfaceC41010o2 f149160v;

    public C41033r1(String str, Type type, int i11, long j11, String str2, String str3, Type type2, Class cls, Method method) {
        super(str, i11, j11, str2, str3, type2, cls, null, method);
        this.f149158t = type;
        if (type instanceof Class) {
            this.f149159u = (Class) type;
        } else {
            this.f149159u = C4271s0.m11195k(type);
        }
    }

    /* renamed from: R */
    public void m166139R(JSONWriter jSONWriter, boolean z11, Object[] objArr) {
        InterfaceC41010o2 interfaceC41010o2;
        Class<?> cls;
        boolean zM10329x0;
        JSONWriter jSONWriter2;
        String strM10257Z0;
        String strM10260a1;
        if (z11) {
            m166061B(jSONWriter);
        }
        boolean zM10329x02 = jSONWriter.m10329x0();
        if (zM10329x02 && (strM10260a1 = jSONWriter.m10260a1(this.f148900a, objArr)) != null) {
            jSONWriter.mo10298n2(strM10260a1);
            return;
        }
        int i11 = 0;
        Class<?> cls2 = null;
        if (!jSONWriter.mo10326w0()) {
            jSONWriter.mo10268d1();
            InterfaceC41010o2 interfaceC41010o2Mo166074e = null;
            while (i11 < objArr.length) {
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
                i11++;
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
        InterfaceC41010o2 interfaceC41010o22 = null;
        while (i11 < length) {
            Object obj2 = objArr[i11];
            if (obj2 == null) {
                jSONWriter.mo10277g2();
                jSONWriter2 = jSONWriter;
            } else {
                Class<?> cls5 = obj2.getClass();
                if (cls5 != cls2) {
                    zM10329x0 = jSONWriter.m10329x0();
                    InterfaceC41010o2 interfaceC41010o2Mo166074e2 = mo166074e(jSONWriter, cls5);
                    if (zM10329x0) {
                        zM10329x0 = !C40917c7.m166019l(cls5);
                    }
                    interfaceC41010o2 = interfaceC41010o2Mo166074e2;
                    cls = cls5;
                } else {
                    interfaceC41010o2 = interfaceC41010o22;
                    cls = cls2;
                    zM10329x0 = zM10329x02;
                }
                if (!zM10329x0 || (strM10257Z0 = jSONWriter.m10257Z0(i11, obj2)) == null) {
                    jSONWriter2 = jSONWriter;
                    interfaceC41010o2.mo9791m(jSONWriter2, obj2, Integer.valueOf(i11), this.f149158t, this.f148903d);
                    if (zM10329x0) {
                        jSONWriter2.m10253X0(obj2);
                    }
                } else {
                    jSONWriter.mo10298n2(strM10257Z0);
                    jSONWriter.m10253X0(obj2);
                    jSONWriter2 = jSONWriter;
                }
                cls2 = cls;
                interfaceC41010o22 = interfaceC41010o2;
            }
            i11++;
            jSONWriter = jSONWriter2;
        }
        JSONWriter jSONWriter3 = jSONWriter;
        if (zM10329x02) {
            jSONWriter3.m10253X0(objArr);
        }
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: a */
    public Object mo165991a(Object obj) {
        try {
            return this.f148908i.invoke(obj, null);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e11) {
            throw new JSONException("field.get error, " + this.f148900a, e11);
        }
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: e */
    public InterfaceC41010o2 mo166074e(JSONWriter jSONWriter, Type type) {
        if (type != null && type != this.f149158t) {
            return jSONWriter.m10293m0(type, null);
        }
        InterfaceC41010o2 interfaceC41010o2 = this.f149160v;
        if (interfaceC41010o2 != null) {
            return interfaceC41010o2;
        }
        InterfaceC41010o2 interfaceC41010o2M10293m0 = jSONWriter.m10293m0(this.f149158t, this.f149159u);
        this.f149160v = interfaceC41010o2M10293m0;
        return interfaceC41010o2M10293m0;
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: P */
    public void mo165990P(JSONWriter jSONWriter, T t11) {
        Object[] objArr = (Object[]) mo165991a(t11);
        if (objArr == null) {
            jSONWriter.mo10277g2();
        } else {
            m166139R(jSONWriter, false, objArr);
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
        m166139R(jSONWriter, true, objArr);
        return true;
    }
}
