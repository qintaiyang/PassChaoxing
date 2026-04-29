package p379w1;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C3745s0;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.r1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7600r1<T> extends AbstractC7494e<T> {

    /* renamed from: t */
    public final Type f23501t;

    /* renamed from: u */
    public final Class f23502u;

    /* renamed from: v */
    public InterfaceC7577o2 f23503v;

    public C7600r1(String str, Type type, int i9, long j9, String str2, String str3, Type type2, Class cls, Method method) {
        super(str, i9, j9, str2, str3, type2, cls, null, method);
        this.f23501t = type;
        if (type instanceof Class) {
            this.f23502u = (Class) type;
        } else {
            this.f23502u = C3745s0.m7913k(type);
        }
    }

    /* renamed from: R */
    public void m25083R(JSONWriter jSONWriter, boolean z9, Object[] objArr) {
        InterfaceC7577o2 interfaceC7577o2;
        Class<?> cls;
        boolean zM7047x0;
        JSONWriter jSONWriter2;
        String strM6975Z0;
        String strM6978a1;
        if (z9) {
            m25005B(jSONWriter);
        }
        boolean zM7047x02 = jSONWriter.m7047x0();
        if (zM7047x02 && (strM6978a1 = jSONWriter.m6978a1(this.f23243a, objArr)) != null) {
            jSONWriter.mo7016n2(strM6978a1);
            return;
        }
        int i9 = 0;
        Class<?> cls2 = null;
        if (!jSONWriter.mo7044w0()) {
            jSONWriter.mo6986d1();
            InterfaceC7577o2 interfaceC7577o2Mo25018e = null;
            while (i9 < objArr.length) {
                if (i9 != 0) {
                    jSONWriter.mo7045w1();
                }
                Object obj = objArr[i9];
                if (obj == null) {
                    jSONWriter.mo6995g2();
                } else {
                    Class<?> cls3 = obj.getClass();
                    if (cls3 != cls2) {
                        interfaceC7577o2Mo25018e = mo25018e(jSONWriter, cls3);
                        cls2 = cls3;
                    }
                    interfaceC7577o2Mo25018e.mo6506y(jSONWriter, obj);
                }
                i9++;
            }
            jSONWriter.mo6996h();
            return;
        }
        Class<?> cls4 = objArr.getClass();
        if (cls4 != this.f23245c) {
            jSONWriter.mo7043v2(C3745s0.m7914l(cls4));
        }
        int length = objArr.length;
        jSONWriter.mo6988e1(length);
        InterfaceC7577o2 interfaceC7577o22 = null;
        while (i9 < length) {
            Object obj2 = objArr[i9];
            if (obj2 == null) {
                jSONWriter.mo6995g2();
                jSONWriter2 = jSONWriter;
            } else {
                Class<?> cls5 = obj2.getClass();
                if (cls5 != cls2) {
                    zM7047x0 = jSONWriter.m7047x0();
                    InterfaceC7577o2 interfaceC7577o2Mo25018e2 = mo25018e(jSONWriter, cls5);
                    if (zM7047x0) {
                        zM7047x0 = !C7484c7.m24963l(cls5);
                    }
                    interfaceC7577o2 = interfaceC7577o2Mo25018e2;
                    cls = cls5;
                } else {
                    interfaceC7577o2 = interfaceC7577o22;
                    cls = cls2;
                    zM7047x0 = zM7047x02;
                }
                if (!zM7047x0 || (strM6975Z0 = jSONWriter.m6975Z0(i9, obj2)) == null) {
                    jSONWriter2 = jSONWriter;
                    interfaceC7577o2.mo6503m(jSONWriter2, obj2, Integer.valueOf(i9), this.f23501t, this.f23246d);
                    if (zM7047x0) {
                        jSONWriter2.m6971X0(obj2);
                    }
                } else {
                    jSONWriter.mo7016n2(strM6975Z0);
                    jSONWriter.m6971X0(obj2);
                    jSONWriter2 = jSONWriter;
                }
                cls2 = cls;
                interfaceC7577o22 = interfaceC7577o2;
            }
            i9++;
            jSONWriter = jSONWriter2;
        }
        JSONWriter jSONWriter3 = jSONWriter;
        if (zM7047x02) {
            jSONWriter3.m6971X0(objArr);
        }
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: a */
    public Object mo24935a(Object obj) {
        try {
            return this.f23251i.invoke(obj, null);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e10) {
            throw new JSONException("field.get error, " + this.f23243a, e10);
        }
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: e */
    public InterfaceC7577o2 mo25018e(JSONWriter jSONWriter, Type type) {
        if (type != null && type != this.f23501t) {
            return jSONWriter.m7011m0(type, null);
        }
        InterfaceC7577o2 interfaceC7577o2 = this.f23503v;
        if (interfaceC7577o2 != null) {
            return interfaceC7577o2;
        }
        InterfaceC7577o2 interfaceC7577o2M7011m0 = jSONWriter.m7011m0(this.f23501t, this.f23502u);
        this.f23503v = interfaceC7577o2M7011m0;
        return interfaceC7577o2M7011m0;
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: P */
    public void mo24934P(JSONWriter jSONWriter, T t9) {
        Object[] objArr = (Object[]) mo24935a(t9);
        if (objArr == null) {
            jSONWriter.mo6995g2();
        } else {
            m25083R(jSONWriter, false, objArr);
        }
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: q */
    public boolean mo24936q(JSONWriter jSONWriter, T t9) {
        Object[] objArr = (Object[]) mo24935a(t9);
        if (objArr == null) {
            if (((this.f23246d | jSONWriter.m6990f0()) & (JSONWriter.Feature.WriteNulls.mask | JSONWriter.Feature.NullAsDefaultValue.mask | JSONWriter.Feature.WriteNullListAsEmpty.mask)) != 0) {
                m25005B(jSONWriter);
                jSONWriter.mo7012m1();
                return true;
            }
            return false;
        }
        m25083R(jSONWriter, true, objArr);
        return true;
    }
}
