package p1035w1;

import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C4271s0;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Date;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.h1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC40953h1<T> extends AbstractC40927e<T> {

    /* renamed from: t */
    public final Type f148956t;

    /* renamed from: u */
    public final Class f148957u;

    /* renamed from: v */
    public final boolean f148958v;

    /* renamed from: w */
    public InterfaceC41010o2 f148959w;

    /* renamed from: x */
    public InterfaceC41010o2 f148960x;

    public AbstractC40953h1(String str, Type type, int i11, long j11, String str2, String str3, Type type2, Class cls, Field field, Method method) {
        super(str, i11, j11, str2, str3, type2, cls, field, method);
        Type type3 = type == null ? Object.class : type;
        this.f148956t = type3;
        if (type3 instanceof Class) {
            Class cls2 = (Class) type;
            this.f148957u = cls2;
            if (cls2 != null) {
                if (Enum.class.isAssignableFrom(cls2)) {
                    this.f148959w = new C40924d5(cls, cls2, j11);
                } else if (cls2 == String.class) {
                    this.f148959w = C40933e5.f148932b;
                } else {
                    this.f148959w = new C40915c5(cls, type2, cls2, type, j11);
                }
            }
        } else {
            this.f148957u = C4271s0.m11195k(type);
        }
        Class cls3 = this.f148957u;
        this.f148958v = cls3 == null ? false : C40917c7.m166019l(cls3);
        if (str2 == null || this.f148957u != Date.class) {
            return;
        }
        this.f148960x = new C40980k4(str2, null);
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: L */
    public void mo166067L(JSONWriter jSONWriter, boolean z11, List list) {
        Class<?> cls;
        long j11;
        String strM10257Z0;
        boolean z12;
        Class<?> cls2;
        long j12;
        String strM10257Z02;
        JSONWriter jSONWriter2 = jSONWriter;
        long jM10272f0 = this.f148903d | jSONWriter.m10272f0();
        boolean z13 = (JSONWriter.Feature.ReferenceDetection.mask & jM10272f0) != 0;
        boolean z14 = (JSONWriter.Feature.BeanToArray.mask & jM10272f0) != 0;
        if ((JSONWriter.Feature.NotWriteEmptyArray.mask & jM10272f0) != 0 && list.isEmpty() && z11) {
            return;
        }
        if (z11) {
            m166061B(jSONWriter);
        }
        Class<?> cls3 = null;
        if (!jSONWriter.mo10326w0()) {
            long j13 = jM10272f0;
            jSONWriter.mo10268d1();
            InterfaceC41010o2 interfaceC41010o2Mo166074e = null;
            int i11 = 0;
            while (i11 < list.size()) {
                if (i11 != 0) {
                    jSONWriter.mo10327w1();
                }
                Object obj = list.get(i11);
                if (obj == null) {
                    jSONWriter.mo10277g2();
                } else {
                    Class<?> cls4 = obj.getClass();
                    if (cls4 == String.class) {
                        jSONWriter.mo10305p2((String) obj);
                    } else {
                        if (cls4 == cls3) {
                            cls = cls3;
                        } else {
                            interfaceC41010o2Mo166074e = mo166074e(jSONWriter, cls4);
                            cls = cls4;
                        }
                        if (!z13 || (strM10257Z0 = jSONWriter.m10257Z0(i11, obj)) == null) {
                            j11 = j13;
                            interfaceC41010o2Mo166074e.mo9787c(jSONWriter2, obj, null, this.f148956t, j11);
                            if (z13) {
                                jSONWriter.m10253X0(obj);
                            }
                            i11++;
                            j13 = j11;
                            cls3 = cls;
                        } else {
                            jSONWriter.mo10298n2(strM10257Z0);
                            jSONWriter.m10253X0(obj);
                            j11 = j13;
                            i11++;
                            j13 = j11;
                            cls3 = cls;
                        }
                    }
                }
                cls = cls3;
                j11 = j13;
                i11++;
                j13 = j11;
                cls3 = cls;
            }
            jSONWriter.mo10278h();
            return;
        }
        int size = list.size();
        if (jSONWriter.m10234H0(list, this.f148902c)) {
            jSONWriter.mo10325v2(C4271s0.m11196l(list.getClass()));
        }
        jSONWriter.mo10270e1(size);
        InterfaceC41010o2 interfaceC41010o2Mo166074e2 = null;
        int i12 = 0;
        while (i12 < size) {
            long j14 = jM10272f0;
            Object obj2 = list.get(i12);
            if (obj2 == null) {
                jSONWriter.mo10277g2();
            } else {
                Class<?> cls5 = obj2.getClass();
                if (cls5 != cls3) {
                    boolean zM10329x0 = jSONWriter.m10329x0();
                    if (cls5 != this.f148956t || (interfaceC41010o2Mo166074e2 = this.f148960x) == null) {
                        interfaceC41010o2Mo166074e2 = mo166074e(jSONWriter, cls5);
                    }
                    if (zM10329x0) {
                        zM10329x0 = !(cls5 == this.f148957u ? this.f148958v : C40917c7.m166019l(cls5));
                    }
                    z12 = zM10329x0;
                    cls2 = cls5;
                } else {
                    z12 = z13;
                    cls2 = cls3;
                }
                if (!z12 || (strM10257Z02 = jSONWriter.m10257Z0(i12, obj2)) == null) {
                    if (z14) {
                        j12 = j14;
                        interfaceC41010o2Mo166074e2.mo9795z(jSONWriter2, obj2, Integer.valueOf(i12), this.f148956t, j12);
                        jSONWriter2 = jSONWriter;
                    } else {
                        j12 = j14;
                        jSONWriter2 = jSONWriter;
                        interfaceC41010o2Mo166074e2.mo9791m(jSONWriter2, obj2, Integer.valueOf(i12), this.f148956t, j12);
                    }
                    j14 = j12;
                    if (z12) {
                        jSONWriter.m10253X0(obj2);
                    }
                } else {
                    jSONWriter.mo10298n2(strM10257Z02);
                    jSONWriter.m10253X0(obj2);
                }
                cls3 = cls2;
                z13 = z12;
            }
            i12++;
            jM10272f0 = j14;
        }
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: M */
    public void mo166068M(JSONWriter jSONWriter, boolean z11, List<String> list) {
        if (z11) {
            m166061B(jSONWriter);
        }
        int i11 = 0;
        if (jSONWriter.mo10326w0()) {
            if (jSONWriter.m10234H0(list, this.f148902c)) {
                jSONWriter.mo10325v2(C4271s0.m11196l(list.getClass()));
            }
            int size = list.size();
            jSONWriter.mo10270e1(size);
            while (i11 < size) {
                jSONWriter.mo10305p2(list.get(i11));
                i11++;
            }
            return;
        }
        jSONWriter.mo10268d1();
        int size2 = list.size();
        while (i11 < size2) {
            if (i11 != 0) {
                jSONWriter.mo10327w1();
            }
            jSONWriter.mo10305p2(list.get(i11));
            i11++;
        }
        jSONWriter.mo10278h();
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: c */
    public Class mo166072c() {
        return this.f148957u;
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: d */
    public Type mo166073d() {
        return this.f148956t;
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: e */
    public InterfaceC41010o2 mo166074e(JSONWriter jSONWriter, Type type) {
        if (type != null && type != this.f148956t) {
            return jSONWriter.m10293m0(type, null);
        }
        InterfaceC41010o2 interfaceC41010o2 = this.f148960x;
        if (interfaceC41010o2 != null) {
            return interfaceC41010o2;
        }
        InterfaceC41010o2 interfaceC41010o2M10293m0 = jSONWriter.m10293m0(this.f148956t, this.f148957u);
        this.f148960x = interfaceC41010o2M10293m0;
        return interfaceC41010o2M10293m0;
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: h */
    public InterfaceC41010o2 mo166075h(JSONWriter jSONWriter, Class cls) {
        if (this.f148959w != null && this.f148902c.isAssignableFrom(cls)) {
            return this.f148959w;
        }
        if (this.f148959w != null || cls != this.f148902c) {
            return jSONWriter.m10290l0(cls);
        }
        InterfaceC41010o2 interfaceC41010o2M10290l0 = jSONWriter.m10290l0(cls);
        this.f148959w = interfaceC41010o2M10290l0;
        return interfaceC41010o2M10290l0;
    }
}
