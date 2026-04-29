package p1035w1;

import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C4271s0;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import p1035w1.C40939f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.e5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C40933e5 extends C40939f3.a {

    /* renamed from: b */
    public static final C40933e5 f148932b = new C40933e5();

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: c */
    public void mo9787c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        if (obj == null) {
            jSONWriter.mo10277g2();
            return;
        }
        List list = (List) obj;
        jSONWriter.mo10268d1();
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (i11 != 0) {
                jSONWriter.mo10327w1();
            }
            String str = (String) list.get(i11);
            if (str == null) {
                jSONWriter.mo10277g2();
            } else {
                jSONWriter.mo10305p2(str);
            }
        }
        jSONWriter.mo10278h();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002b  */
    @Override // p1035w1.C40939f3.a, p1035w1.InterfaceC41010o2
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo9791m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        Class cls;
        if (obj == null) {
            jSONWriter.mo10294m1();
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
        if (jSONWriter.m10232G0(obj, cls, j11)) {
            if (cls2 == C40915c5.f148857l) {
                cls2 = ArrayList.class;
            }
            jSONWriter.mo10325v2(C4271s0.m11196l(cls2));
        }
        List list = (List) obj;
        int size = list.size();
        jSONWriter.mo10270e1(size);
        for (int i11 = 0; i11 < size; i11++) {
            String str = (String) list.get(i11);
            if (str == null) {
                jSONWriter.mo10277g2();
            } else {
                jSONWriter.mo10305p2(str);
            }
        }
        jSONWriter.mo10278h();
    }
}
