package p379w1;

import com.alibaba.fastjson2.C3347i;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C3745s0;
import com.alibaba.fastjson2.util.C3753x;
import java.lang.reflect.Type;
import p379w1.C7506f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.q2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7593q2 extends C7506f3.a {

    /* renamed from: f */
    public static final C7593q2 f23487f = new C7593q2(Object.class);

    /* renamed from: b */
    public final byte[] f23488b;

    /* renamed from: c */
    public final long f23489c;

    /* renamed from: d */
    public final Type f23490d;

    /* renamed from: e */
    public volatile InterfaceC7577o2 f23491e;

    @Override // p379w1.C7506f3.a, p379w1.InterfaceC7577o2
    /* renamed from: m */
    public void mo6503m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        InterfaceC7577o2 interfaceC7577o2;
        JSONWriter jSONWriter2;
        String strM6975Z0;
        if (obj == null) {
            jSONWriter.mo7012m1();
            return;
        }
        boolean zM7047x0 = jSONWriter.m7047x0();
        Object[] objArr = (Object[]) obj;
        if (jSONWriter.m6952H0(obj, type)) {
            jSONWriter.mo7046w2(this.f23488b, this.f23489c);
        }
        jSONWriter.mo6988e1(objArr.length);
        Class<?> cls = null;
        boolean zM7047x02 = zM7047x0;
        int i9 = 0;
        InterfaceC7577o2 interfaceC7577o22 = null;
        while (i9 < objArr.length) {
            Object obj3 = objArr[i9];
            if (obj3 == null) {
                jSONWriter.mo6995g2();
                jSONWriter2 = jSONWriter;
            } else {
                Class<?> cls2 = obj3.getClass();
                if (cls2 == cls) {
                    interfaceC7577o2 = interfaceC7577o22;
                } else {
                    zM7047x02 = jSONWriter.m7047x0();
                    InterfaceC7577o2 interfaceC7577o2M7008l0 = jSONWriter.m7008l0(cls2);
                    if (zM7047x02) {
                        zM7047x02 = !C7484c7.m24963l(cls2);
                    }
                    interfaceC7577o2 = interfaceC7577o2M7008l0;
                    cls = cls2;
                }
                if (!zM7047x02 || (strM6975Z0 = jSONWriter.m6975Z0(i9, obj3)) == null) {
                    jSONWriter2 = jSONWriter;
                    interfaceC7577o2.mo6503m(jSONWriter2, obj3, Integer.valueOf(i9), this.f23490d, 0L);
                    if (zM7047x02) {
                        jSONWriter2.m6971X0(obj3);
                    }
                } else {
                    jSONWriter.mo7016n2(strM6975Z0);
                    jSONWriter.m6971X0(obj3);
                    jSONWriter2 = jSONWriter;
                }
                interfaceC7577o22 = interfaceC7577o2;
            }
            i9++;
            jSONWriter = jSONWriter2;
        }
    }

    public C7593q2(Type type) {
        this.f23490d = type;
        if (type == Object.class) {
            this.f23488b = C3347i.m7268H("[O");
            this.f23489c = C3753x.m7964a("[0");
            return;
        }
        String str = '[' + C3745s0.m7914l((Class) type);
        this.f23488b = C3347i.m7268H(str);
        this.f23489c = C3753x.m7964a(str);
    }

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: c */
    public void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        String strM6975Z0;
        if (jSONWriter.mo7044w0()) {
            mo6503m(jSONWriter, obj, obj2, type, j9);
            return;
        }
        if (obj == null) {
            jSONWriter.mo7012m1();
            return;
        }
        boolean zM7047x0 = jSONWriter.m7047x0();
        Object[] objArr = (Object[]) obj;
        jSONWriter.mo6986d1();
        Class<?> cls = null;
        InterfaceC7577o2 interfaceC7577o2M7008l0 = null;
        for (int i9 = 0; i9 < objArr.length; i9++) {
            if (i9 != 0) {
                jSONWriter.mo7045w1();
            }
            Object obj3 = objArr[i9];
            if (obj3 == null) {
                jSONWriter.mo6995g2();
            } else {
                Class<?> cls2 = obj3.getClass();
                if (cls2 != cls) {
                    zM7047x0 = jSONWriter.m7047x0();
                    interfaceC7577o2M7008l0 = jSONWriter.m7008l0(cls2);
                    if (zM7047x0) {
                        zM7047x0 = !C7484c7.m24963l(cls2);
                    }
                    cls = cls2;
                }
                if (zM7047x0 && (strM6975Z0 = jSONWriter.m6975Z0(i9, obj3)) != null) {
                    jSONWriter.mo7016n2(strM6975Z0);
                    jSONWriter.m6971X0(obj3);
                } else {
                    interfaceC7577o2M7008l0.mo6499c(jSONWriter, obj3, Integer.valueOf(i9), this.f23490d, j9);
                    if (zM7047x0) {
                        jSONWriter.m6971X0(obj3);
                    }
                }
            }
        }
        jSONWriter.mo6996h();
    }
}
