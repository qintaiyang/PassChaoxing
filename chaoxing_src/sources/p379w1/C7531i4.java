package p379w1;

import com.alibaba.fastjson2.C3347i;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C3745s0;
import com.alibaba.fastjson2.util.C3753x;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import p379w1.C7506f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.i4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7531i4 extends C7506f3.a {

    /* renamed from: d */
    public static final C7531i4 f23323d = new C7531i4();

    /* renamed from: e */
    public static final byte[] f23324e = C3347i.m7268H(C3745s0.m7914l(LinkedHashSet.class));

    /* renamed from: f */
    public static final long f23325f = C3753x.m7964a(C3745s0.m7914l(LinkedHashSet.class));

    /* renamed from: g */
    public static final byte[] f23326g = C3347i.m7268H(C3745s0.m7914l(TreeSet.class));

    /* renamed from: h */
    public static final long f23327h = C3753x.m7964a(C3745s0.m7914l(TreeSet.class));

    /* renamed from: b */
    public Type f23328b;

    /* renamed from: c */
    public long f23329c;

    @Override // p379w1.C7506f3.a, p379w1.InterfaceC7577o2
    /* renamed from: m */
    public void mo6503m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        Class cls;
        Type type2;
        Class<?> cls2;
        Type type3;
        String strM6975Z0;
        if (obj == null) {
            jSONWriter.mo6995g2();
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
        boolean zM6952H0 = jSONWriter.m6952H0(obj, cls);
        if (zM6952H0 && ((cls == Set.class && cls4 == HashSet.class) || (type == Collection.class && cls4 == ArrayList.class))) {
            zM6952H0 = false;
        }
        if (zM6952H0) {
            if (cls4 == LinkedHashSet.class) {
                jSONWriter.mo7046w2(f23324e, f23325f);
            } else if (cls4 == TreeSet.class) {
                jSONWriter.mo7046w2(f23326g, f23327h);
            } else {
                jSONWriter.mo7043v2(C3745s0.m7914l(cls4));
            }
        }
        boolean zM7047x0 = (collection.size() <= 1 || (collection instanceof SortedSet) || (collection instanceof LinkedHashSet)) ? jSONWriter.m7047x0() : false;
        jSONWriter.mo6988e1(collection.size());
        InterfaceC7577o2 interfaceC7577o2M7008l0 = null;
        int i9 = 0;
        for (Object obj3 : collection) {
            if (obj3 == null) {
                jSONWriter.mo6995g2();
                cls2 = cls3;
            } else {
                Class<?> cls5 = obj3.getClass();
                if (cls5 == cls3) {
                    cls2 = cls3;
                } else {
                    interfaceC7577o2M7008l0 = jSONWriter.m7008l0(cls5);
                    cls2 = cls5;
                }
                boolean z9 = zM7047x0 && !C7484c7.m24963l(cls5);
                if (!z9 || (strM6975Z0 = jSONWriter.m6975Z0(i9, obj3)) == null) {
                    type3 = type2;
                    interfaceC7577o2M7008l0.mo6503m(jSONWriter, obj3, Integer.valueOf(i9), type3, j9);
                    if (z9) {
                        jSONWriter.m6971X0(obj3);
                    }
                    i9++;
                    type2 = type3;
                    cls3 = cls2;
                } else {
                    jSONWriter.mo7016n2(strM6975Z0);
                    jSONWriter.m6971X0(obj3);
                }
            }
            type3 = type2;
            i9++;
            type2 = type3;
            cls3 = cls2;
        }
    }

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: c */
    public void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        if (jSONWriter.mo7044w0()) {
            mo6503m(jSONWriter, obj, obj2, type, j9);
            return;
        }
        if (obj == null) {
            jSONWriter.mo6995g2();
            return;
        }
        if ((obj instanceof Set) && jSONWriter.m6948F0(obj, this.f23329c | j9)) {
            jSONWriter.mo7007k2("Set");
        }
        jSONWriter.mo6986d1();
        Class<?> cls = null;
        InterfaceC7577o2 interfaceC7577o2M7008l0 = null;
        int i9 = 0;
        for (Object obj3 : (Iterable) obj) {
            if (i9 != 0) {
                jSONWriter.mo7045w1();
            }
            if (obj3 == null) {
                jSONWriter.mo6995g2();
            } else {
                Class<?> cls2 = obj3.getClass();
                if (cls2 != cls) {
                    interfaceC7577o2M7008l0 = jSONWriter.m7008l0(cls2);
                    cls = cls2;
                }
                InterfaceC7577o2 interfaceC7577o2 = interfaceC7577o2M7008l0;
                interfaceC7577o2.mo6499c(jSONWriter, obj3, Integer.valueOf(i9), this.f23328b, this.f23329c);
                i9++;
                interfaceC7577o2M7008l0 = interfaceC7577o2;
            }
        }
        jSONWriter.mo6996h();
    }
}
