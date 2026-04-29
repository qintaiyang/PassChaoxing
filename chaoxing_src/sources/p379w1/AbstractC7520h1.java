package p379w1;

import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C3745s0;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Date;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.h1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC7520h1<T> extends AbstractC7494e<T> {

    /* renamed from: t */
    public final Type f23299t;

    /* renamed from: u */
    public final Class f23300u;

    /* renamed from: v */
    public final boolean f23301v;

    /* renamed from: w */
    public InterfaceC7577o2 f23302w;

    /* renamed from: x */
    public InterfaceC7577o2 f23303x;

    public AbstractC7520h1(String str, Type type, int i9, long j9, String str2, String str3, Type type2, Class cls, Field field, Method method) {
        super(str, i9, j9, str2, str3, type2, cls, field, method);
        Type type3 = type == null ? Object.class : type;
        this.f23299t = type3;
        if (type3 instanceof Class) {
            Class cls2 = (Class) type;
            this.f23300u = cls2;
            if (cls2 != null) {
                if (Enum.class.isAssignableFrom(cls2)) {
                    this.f23302w = new C7491d5(cls, cls2, j9);
                } else if (cls2 == String.class) {
                    this.f23302w = C7500e5.f23275b;
                } else {
                    this.f23302w = new C7482c5(cls, type2, cls2, type, j9);
                }
            }
        } else {
            this.f23300u = C3745s0.m7913k(type);
        }
        Class cls3 = this.f23300u;
        this.f23301v = cls3 == null ? false : C7484c7.m24963l(cls3);
        if (str2 == null || this.f23300u != Date.class) {
            return;
        }
        this.f23303x = new C7547k4(str2, null);
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: L */
    public void mo25011L(JSONWriter jSONWriter, boolean z9, List list) {
        Class<?> cls;
        long j9;
        String strM6975Z0;
        boolean z10;
        Class<?> cls2;
        long j10;
        String strM6975Z02;
        JSONWriter jSONWriter2 = jSONWriter;
        long jM6990f0 = this.f23246d | jSONWriter.m6990f0();
        boolean z11 = (JSONWriter.Feature.ReferenceDetection.mask & jM6990f0) != 0;
        boolean z12 = (JSONWriter.Feature.BeanToArray.mask & jM6990f0) != 0;
        if ((JSONWriter.Feature.NotWriteEmptyArray.mask & jM6990f0) != 0 && list.isEmpty() && z9) {
            return;
        }
        if (z9) {
            m25005B(jSONWriter);
        }
        Class<?> cls3 = null;
        if (!jSONWriter.mo7044w0()) {
            long j11 = jM6990f0;
            jSONWriter.mo6986d1();
            InterfaceC7577o2 interfaceC7577o2Mo25018e = null;
            int i9 = 0;
            while (i9 < list.size()) {
                if (i9 != 0) {
                    jSONWriter.mo7045w1();
                }
                Object obj = list.get(i9);
                if (obj == null) {
                    jSONWriter.mo6995g2();
                } else {
                    Class<?> cls4 = obj.getClass();
                    if (cls4 == String.class) {
                        jSONWriter.mo7023p2((String) obj);
                    } else {
                        if (cls4 == cls3) {
                            cls = cls3;
                        } else {
                            interfaceC7577o2Mo25018e = mo25018e(jSONWriter, cls4);
                            cls = cls4;
                        }
                        if (!z11 || (strM6975Z0 = jSONWriter.m6975Z0(i9, obj)) == null) {
                            j9 = j11;
                            interfaceC7577o2Mo25018e.mo6499c(jSONWriter2, obj, null, this.f23299t, j9);
                            if (z11) {
                                jSONWriter.m6971X0(obj);
                            }
                            i9++;
                            j11 = j9;
                            cls3 = cls;
                        } else {
                            jSONWriter.mo7016n2(strM6975Z0);
                            jSONWriter.m6971X0(obj);
                            j9 = j11;
                            i9++;
                            j11 = j9;
                            cls3 = cls;
                        }
                    }
                }
                cls = cls3;
                j9 = j11;
                i9++;
                j11 = j9;
                cls3 = cls;
            }
            jSONWriter.mo6996h();
            return;
        }
        int size = list.size();
        if (jSONWriter.m6952H0(list, this.f23245c)) {
            jSONWriter.mo7043v2(C3745s0.m7914l(list.getClass()));
        }
        jSONWriter.mo6988e1(size);
        InterfaceC7577o2 interfaceC7577o2Mo25018e2 = null;
        int i10 = 0;
        while (i10 < size) {
            long j12 = jM6990f0;
            Object obj2 = list.get(i10);
            if (obj2 == null) {
                jSONWriter.mo6995g2();
            } else {
                Class<?> cls5 = obj2.getClass();
                if (cls5 != cls3) {
                    boolean zM7047x0 = jSONWriter.m7047x0();
                    if (cls5 != this.f23299t || (interfaceC7577o2Mo25018e2 = this.f23303x) == null) {
                        interfaceC7577o2Mo25018e2 = mo25018e(jSONWriter, cls5);
                    }
                    if (zM7047x0) {
                        zM7047x0 = !(cls5 == this.f23300u ? this.f23301v : C7484c7.m24963l(cls5));
                    }
                    z10 = zM7047x0;
                    cls2 = cls5;
                } else {
                    z10 = z11;
                    cls2 = cls3;
                }
                if (!z10 || (strM6975Z02 = jSONWriter.m6975Z0(i10, obj2)) == null) {
                    if (z12) {
                        j10 = j12;
                        interfaceC7577o2Mo25018e2.mo6507z(jSONWriter2, obj2, Integer.valueOf(i10), this.f23299t, j10);
                        jSONWriter2 = jSONWriter;
                    } else {
                        j10 = j12;
                        jSONWriter2 = jSONWriter;
                        interfaceC7577o2Mo25018e2.mo6503m(jSONWriter2, obj2, Integer.valueOf(i10), this.f23299t, j10);
                    }
                    j12 = j10;
                    if (z10) {
                        jSONWriter.m6971X0(obj2);
                    }
                } else {
                    jSONWriter.mo7016n2(strM6975Z02);
                    jSONWriter.m6971X0(obj2);
                }
                cls3 = cls2;
                z11 = z10;
            }
            i10++;
            jM6990f0 = j12;
        }
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: M */
    public void mo25012M(JSONWriter jSONWriter, boolean z9, List<String> list) {
        if (z9) {
            m25005B(jSONWriter);
        }
        int i9 = 0;
        if (jSONWriter.mo7044w0()) {
            if (jSONWriter.m6952H0(list, this.f23245c)) {
                jSONWriter.mo7043v2(C3745s0.m7914l(list.getClass()));
            }
            int size = list.size();
            jSONWriter.mo6988e1(size);
            while (i9 < size) {
                jSONWriter.mo7023p2(list.get(i9));
                i9++;
            }
            return;
        }
        jSONWriter.mo6986d1();
        int size2 = list.size();
        while (i9 < size2) {
            if (i9 != 0) {
                jSONWriter.mo7045w1();
            }
            jSONWriter.mo7023p2(list.get(i9));
            i9++;
        }
        jSONWriter.mo6996h();
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: c */
    public Class mo25016c() {
        return this.f23300u;
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: d */
    public Type mo25017d() {
        return this.f23299t;
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: e */
    public InterfaceC7577o2 mo25018e(JSONWriter jSONWriter, Type type) {
        if (type != null && type != this.f23299t) {
            return jSONWriter.m7011m0(type, null);
        }
        InterfaceC7577o2 interfaceC7577o2 = this.f23303x;
        if (interfaceC7577o2 != null) {
            return interfaceC7577o2;
        }
        InterfaceC7577o2 interfaceC7577o2M7011m0 = jSONWriter.m7011m0(this.f23299t, this.f23300u);
        this.f23303x = interfaceC7577o2M7011m0;
        return interfaceC7577o2M7011m0;
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: h */
    public InterfaceC7577o2 mo25019h(JSONWriter jSONWriter, Class cls) {
        if (this.f23302w != null && this.f23245c.isAssignableFrom(cls)) {
            return this.f23302w;
        }
        if (this.f23302w != null || cls != this.f23245c) {
            return jSONWriter.m7008l0(cls);
        }
        InterfaceC7577o2 interfaceC7577o2M7008l0 = jSONWriter.m7008l0(cls);
        this.f23302w = interfaceC7577o2M7008l0;
        return interfaceC7577o2M7008l0;
    }
}
