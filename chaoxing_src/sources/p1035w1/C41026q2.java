package p1035w1;

import com.alibaba.fastjson2.C3873i;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C4271s0;
import com.alibaba.fastjson2.util.C4279x;
import java.lang.reflect.Type;
import p1035w1.C40939f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.q2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C41026q2 extends C40939f3.a {

    /* renamed from: f */
    public static final C41026q2 f149144f = new C41026q2(Object.class);

    /* renamed from: b */
    public final byte[] f149145b;

    /* renamed from: c */
    public final long f149146c;

    /* renamed from: d */
    public final Type f149147d;

    /* renamed from: e */
    public volatile InterfaceC41010o2 f149148e;

    @Override // p1035w1.C40939f3.a, p1035w1.InterfaceC41010o2
    /* renamed from: m */
    public void mo9791m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        InterfaceC41010o2 interfaceC41010o2;
        JSONWriter jSONWriter2;
        String strM10257Z0;
        if (obj == null) {
            jSONWriter.mo10294m1();
            return;
        }
        boolean zM10329x0 = jSONWriter.m10329x0();
        Object[] objArr = (Object[]) obj;
        if (jSONWriter.m10234H0(obj, type)) {
            jSONWriter.mo10328w2(this.f149145b, this.f149146c);
        }
        jSONWriter.mo10270e1(objArr.length);
        Class<?> cls = null;
        boolean zM10329x02 = zM10329x0;
        int i11 = 0;
        InterfaceC41010o2 interfaceC41010o22 = null;
        while (i11 < objArr.length) {
            Object obj3 = objArr[i11];
            if (obj3 == null) {
                jSONWriter.mo10277g2();
                jSONWriter2 = jSONWriter;
            } else {
                Class<?> cls2 = obj3.getClass();
                if (cls2 == cls) {
                    interfaceC41010o2 = interfaceC41010o22;
                } else {
                    zM10329x02 = jSONWriter.m10329x0();
                    InterfaceC41010o2 interfaceC41010o2M10290l0 = jSONWriter.m10290l0(cls2);
                    if (zM10329x02) {
                        zM10329x02 = !C40917c7.m166019l(cls2);
                    }
                    interfaceC41010o2 = interfaceC41010o2M10290l0;
                    cls = cls2;
                }
                if (!zM10329x02 || (strM10257Z0 = jSONWriter.m10257Z0(i11, obj3)) == null) {
                    jSONWriter2 = jSONWriter;
                    interfaceC41010o2.mo9791m(jSONWriter2, obj3, Integer.valueOf(i11), this.f149147d, 0L);
                    if (zM10329x02) {
                        jSONWriter2.m10253X0(obj3);
                    }
                } else {
                    jSONWriter.mo10298n2(strM10257Z0);
                    jSONWriter.m10253X0(obj3);
                    jSONWriter2 = jSONWriter;
                }
                interfaceC41010o22 = interfaceC41010o2;
            }
            i11++;
            jSONWriter = jSONWriter2;
        }
    }

    public C41026q2(Type type) {
        this.f149147d = type;
        if (type == Object.class) {
            this.f149145b = C3873i.m10550H("[O");
            this.f149146c = C4279x.m11246a("[0");
            return;
        }
        String str = '[' + C4271s0.m11196l((Class) type);
        this.f149145b = C3873i.m10550H(str);
        this.f149146c = C4279x.m11246a(str);
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: c */
    public void mo9787c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        String strM10257Z0;
        if (jSONWriter.mo10326w0()) {
            mo9791m(jSONWriter, obj, obj2, type, j11);
            return;
        }
        if (obj == null) {
            jSONWriter.mo10294m1();
            return;
        }
        boolean zM10329x0 = jSONWriter.m10329x0();
        Object[] objArr = (Object[]) obj;
        jSONWriter.mo10268d1();
        Class<?> cls = null;
        InterfaceC41010o2 interfaceC41010o2M10290l0 = null;
        for (int i11 = 0; i11 < objArr.length; i11++) {
            if (i11 != 0) {
                jSONWriter.mo10327w1();
            }
            Object obj3 = objArr[i11];
            if (obj3 == null) {
                jSONWriter.mo10277g2();
            } else {
                Class<?> cls2 = obj3.getClass();
                if (cls2 != cls) {
                    zM10329x0 = jSONWriter.m10329x0();
                    interfaceC41010o2M10290l0 = jSONWriter.m10290l0(cls2);
                    if (zM10329x0) {
                        zM10329x0 = !C40917c7.m166019l(cls2);
                    }
                    cls = cls2;
                }
                if (zM10329x0 && (strM10257Z0 = jSONWriter.m10257Z0(i11, obj3)) != null) {
                    jSONWriter.mo10298n2(strM10257Z0);
                    jSONWriter.m10253X0(obj3);
                } else {
                    interfaceC41010o2M10290l0.mo9787c(jSONWriter, obj3, Integer.valueOf(i11), this.f149147d, j11);
                    if (zM10329x0) {
                        jSONWriter.m10253X0(obj3);
                    }
                }
            }
        }
        jSONWriter.mo10278h();
    }
}
