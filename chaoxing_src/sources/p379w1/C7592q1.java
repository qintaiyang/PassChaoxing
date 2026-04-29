package p379w1;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C3745s0;
import java.lang.reflect.Field;
import java.lang.reflect.Type;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.q1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7592q1<T> extends AbstractC7494e<T> {

    /* renamed from: t */
    public final Type f23484t;

    /* renamed from: u */
    public final Class f23485u;

    /* renamed from: v */
    public InterfaceC7577o2 f23486v;

    public C7592q1(String str, Type type, int i9, long j9, String str2, String str3, Type type2, Class cls, Field field) {
        super(str, i9, j9, str2, str3, type2, cls, field, null);
        this.f23484t = type;
        if (type instanceof Class) {
            this.f23485u = (Class) type;
        } else {
            this.f23485u = C3745s0.m7913k(type);
        }
    }

    /* renamed from: R */
    public void m25080R(JSONWriter jSONWriter, boolean z9, Object[] objArr) {
        Class<?> cls;
        boolean z10;
        String strM6975Z0;
        String strM6978a1;
        long jM6990f0 = jSONWriter.m6990f0();
        boolean z11 = (JSONWriter.Feature.ReferenceDetection.mask & jM6990f0) != 0;
        if (z9) {
            if (objArr.length == 0 && (jM6990f0 & JSONWriter.Feature.NotWriteEmptyArray.mask) != 0) {
                return;
            } else {
                m25005B(jSONWriter);
            }
        }
        if (z11 && (strM6978a1 = jSONWriter.m6978a1(this.f23243a, objArr)) != null) {
            jSONWriter.mo7016n2(strM6978a1);
            return;
        }
        Class<?> cls2 = null;
        if (!jSONWriter.mo7044w0()) {
            jSONWriter.mo6986d1();
            InterfaceC7577o2 interfaceC7577o2Mo25018e = null;
            for (int i9 = 0; i9 < objArr.length; i9++) {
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
        InterfaceC7577o2 interfaceC7577o2 = null;
        for (int i10 = 0; i10 < length; i10++) {
            Object obj2 = objArr[i10];
            if (obj2 == null) {
                jSONWriter.mo6995g2();
            } else {
                Class<?> cls5 = obj2.getClass();
                if (cls5 != cls2) {
                    boolean zM7047x0 = jSONWriter.m7047x0();
                    InterfaceC7577o2 interfaceC7577o2Mo25018e2 = mo25018e(jSONWriter, cls5);
                    if (zM7047x0) {
                        zM7047x0 = !C7484c7.m24963l(cls5);
                    }
                    z10 = zM7047x0;
                    interfaceC7577o2 = interfaceC7577o2Mo25018e2;
                    cls = cls5;
                } else {
                    cls = cls2;
                    z10 = z11;
                }
                if (!z10 || (strM6975Z0 = jSONWriter.m6975Z0(i10, obj2)) == null) {
                    interfaceC7577o2.mo6503m(jSONWriter, obj2, Integer.valueOf(i10), this.f23484t, this.f23246d);
                    if (z10) {
                        jSONWriter.m6971X0(obj2);
                    }
                } else {
                    jSONWriter.mo7016n2(strM6975Z0);
                    jSONWriter.m6971X0(obj2);
                }
                cls2 = cls;
            }
        }
        if (z11) {
            jSONWriter.m6971X0(objArr);
        }
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: a */
    public Object mo24935a(Object obj) {
        try {
            return this.f23250h.get(obj);
        } catch (IllegalAccessException | IllegalArgumentException e10) {
            throw new JSONException("field.get error, " + this.f23243a, e10);
        }
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: e */
    public InterfaceC7577o2 mo25018e(JSONWriter jSONWriter, Type type) {
        if (type != null && type != this.f23484t) {
            return jSONWriter.m7011m0(type, null);
        }
        InterfaceC7577o2 interfaceC7577o2 = this.f23486v;
        if (interfaceC7577o2 != null) {
            return interfaceC7577o2;
        }
        InterfaceC7577o2 interfaceC7577o2M7011m0 = jSONWriter.m7011m0(this.f23484t, this.f23485u);
        this.f23486v = interfaceC7577o2M7011m0;
        return interfaceC7577o2M7011m0;
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: h */
    public InterfaceC7577o2 mo25019h(JSONWriter jSONWriter, Class cls) {
        return cls == String[].class ? C7645w6.f23563d : jSONWriter.m7008l0(cls);
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: P */
    public void mo24934P(JSONWriter jSONWriter, T t9) {
        Object[] objArr = (Object[]) mo24935a(t9);
        if (objArr == null) {
            jSONWriter.mo6995g2();
        } else {
            m25080R(jSONWriter, false, objArr);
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
        m25080R(jSONWriter, true, objArr);
        return true;
    }
}
