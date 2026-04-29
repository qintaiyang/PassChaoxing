package p379w1;

import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C3745s0;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import p379w1.C7506f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.e5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7500e5 extends C7506f3.a {

    /* renamed from: b */
    public static final C7500e5 f23275b = new C7500e5();

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: c */
    public void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        if (obj == null) {
            jSONWriter.mo6995g2();
            return;
        }
        List list = (List) obj;
        jSONWriter.mo6986d1();
        for (int i9 = 0; i9 < list.size(); i9++) {
            if (i9 != 0) {
                jSONWriter.mo7045w1();
            }
            String str = (String) list.get(i9);
            if (str == null) {
                jSONWriter.mo6995g2();
            } else {
                jSONWriter.mo7023p2(str);
            }
        }
        jSONWriter.mo6996h();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002b  */
    @Override // p379w1.C7506f3.a, p379w1.InterfaceC7577o2
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo6503m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        Class cls;
        if (obj == null) {
            jSONWriter.mo7012m1();
            return;
        }
        if (type instanceof Class) {
            cls = (Class) type;
        } else if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            if (actualTypeArguments.length == 1) {
                Type type2 = actualTypeArguments[0];
            }
            Type rawType = parameterizedType.getRawType();
            cls = rawType instanceof Class ? (Class) rawType : null;
        }
        Class<?> cls2 = obj.getClass();
        if (jSONWriter.m6950G0(obj, cls, j9)) {
            if (cls2 == C7482c5.f23200l) {
                cls2 = ArrayList.class;
            }
            jSONWriter.mo7043v2(C3745s0.m7914l(cls2));
        }
        List list = (List) obj;
        int size = list.size();
        jSONWriter.mo6988e1(size);
        for (int i9 = 0; i9 < size; i9++) {
            String str = (String) list.get(i9);
            if (str == null) {
                jSONWriter.mo6995g2();
            } else {
                jSONWriter.mo7023p2(str);
            }
        }
        jSONWriter.mo6996h();
    }
}
