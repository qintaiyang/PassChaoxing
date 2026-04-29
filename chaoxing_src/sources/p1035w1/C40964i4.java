package p1035w1;

import com.alibaba.fastjson2.C3873i;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C4271s0;
import com.alibaba.fastjson2.util.C4279x;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import p1035w1.C40939f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.i4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C40964i4 extends C40939f3.a {

    /* renamed from: d */
    public static final C40964i4 f148980d = new C40964i4();

    /* renamed from: e */
    public static final byte[] f148981e = C3873i.m10550H(C4271s0.m11196l(LinkedHashSet.class));

    /* renamed from: f */
    public static final long f148982f = C4279x.m11246a(C4271s0.m11196l(LinkedHashSet.class));

    /* renamed from: g */
    public static final byte[] f148983g = C3873i.m10550H(C4271s0.m11196l(TreeSet.class));

    /* renamed from: h */
    public static final long f148984h = C4279x.m11246a(C4271s0.m11196l(TreeSet.class));

    /* renamed from: b */
    public Type f148985b;

    /* renamed from: c */
    public long f148986c;

    @Override // p1035w1.C40939f3.a, p1035w1.InterfaceC41010o2
    /* renamed from: m */
    public void mo9791m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        Class cls;
        Type type2;
        Class<?> cls2;
        Type type3;
        String strM10257Z0;
        if (obj == null) {
            jSONWriter.mo10277g2();
            return;
        }
        Class<?> cls3 = null;
        if (type instanceof Class) {
            cls = (Class) type;
            type2 = null;
        } else if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            type2 = actualTypeArguments.length == 1 ? actualTypeArguments[0] : null;
            Type rawType = parameterizedType.getRawType();
            cls = rawType instanceof Class ? (Class) rawType : null;
        } else {
            cls = null;
            type2 = null;
        }
        Collection collection = (Collection) obj;
        Class<?> cls4 = obj.getClass();
        boolean zM10234H0 = jSONWriter.m10234H0(obj, cls);
        if (zM10234H0 && ((cls == Set.class && cls4 == HashSet.class) || (type == Collection.class && cls4 == ArrayList.class))) {
            zM10234H0 = false;
        }
        if (zM10234H0) {
            if (cls4 == LinkedHashSet.class) {
                jSONWriter.mo10328w2(f148981e, f148982f);
            } else if (cls4 == TreeSet.class) {
                jSONWriter.mo10328w2(f148983g, f148984h);
            } else {
                jSONWriter.mo10325v2(C4271s0.m11196l(cls4));
            }
        }
        boolean zM10329x0 = (collection.size() <= 1 || (collection instanceof SortedSet) || (collection instanceof LinkedHashSet)) ? jSONWriter.m10329x0() : false;
        jSONWriter.mo10270e1(collection.size());
        InterfaceC41010o2 interfaceC41010o2M10290l0 = null;
        int i11 = 0;
        for (Object obj3 : collection) {
            if (obj3 == null) {
                jSONWriter.mo10277g2();
                cls2 = cls3;
            } else {
                Class<?> cls5 = obj3.getClass();
                if (cls5 == cls3) {
                    cls2 = cls3;
                } else {
                    interfaceC41010o2M10290l0 = jSONWriter.m10290l0(cls5);
                    cls2 = cls5;
                }
                boolean z11 = zM10329x0 && !C40917c7.m166019l(cls5);
                if (!z11 || (strM10257Z0 = jSONWriter.m10257Z0(i11, obj3)) == null) {
                    type3 = type2;
                    interfaceC41010o2M10290l0.mo9791m(jSONWriter, obj3, Integer.valueOf(i11), type3, j11);
                    if (z11) {
                        jSONWriter.m10253X0(obj3);
                    }
                    i11++;
                    type2 = type3;
                    cls3 = cls2;
                } else {
                    jSONWriter.mo10298n2(strM10257Z0);
                    jSONWriter.m10253X0(obj3);
                }
            }
            type3 = type2;
            i11++;
            type2 = type3;
            cls3 = cls2;
        }
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: c */
    public void mo9787c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        if (jSONWriter.mo10326w0()) {
            mo9791m(jSONWriter, obj, obj2, type, j11);
            return;
        }
        if (obj == null) {
            jSONWriter.mo10277g2();
            return;
        }
        if ((obj instanceof Set) && jSONWriter.m10230F0(obj, this.f148986c | j11)) {
            jSONWriter.mo10289k2("Set");
        }
        jSONWriter.mo10268d1();
        Class<?> cls = null;
        InterfaceC41010o2 interfaceC41010o2M10290l0 = null;
        int i11 = 0;
        for (Object obj3 : (Iterable) obj) {
            if (i11 != 0) {
                jSONWriter.mo10327w1();
            }
            if (obj3 == null) {
                jSONWriter.mo10277g2();
            } else {
                Class<?> cls2 = obj3.getClass();
                if (cls2 != cls) {
                    interfaceC41010o2M10290l0 = jSONWriter.m10290l0(cls2);
                    cls = cls2;
                }
                InterfaceC41010o2 interfaceC41010o2 = interfaceC41010o2M10290l0;
                interfaceC41010o2.mo9787c(jSONWriter, obj3, Integer.valueOf(i11), this.f148985b, this.f148986c);
                i11++;
                interfaceC41010o2M10290l0 = interfaceC41010o2;
            }
        }
        jSONWriter.mo10278h();
    }
}
