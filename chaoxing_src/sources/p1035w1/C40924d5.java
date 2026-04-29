package p1035w1;

import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C4271s0;
import java.lang.reflect.Type;
import java.util.List;
import p1035w1.C40939f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.d5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C40924d5 extends C40939f3.a {

    /* renamed from: b */
    public final Class f148895b;

    /* renamed from: c */
    public final Class f148896c;

    /* renamed from: d */
    public final long f148897d;

    /* renamed from: e */
    public byte[] f148898e;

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

    @Override // p1035w1.C40939f3.a, p1035w1.InterfaceC41010o2
    /* renamed from: m */
    public void mo9791m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        JSONWriter jSONWriter2;
        if (obj == null) {
            jSONWriter.mo10277g2();
            return;
        }
        Class<?> cls = obj.getClass();
        if (jSONWriter.m10228E0(obj) && this.f148895b != cls) {
            jSONWriter.mo10325v2(C4271s0.m11196l(cls));
        }
        List list = (List) obj;
        int size = list.size();
        jSONWriter.mo10270e1(size);
        boolean zM10313s0 = jSONWriter.m10313s0(JSONWriter.Feature.WriteEnumUsingToString);
        int i11 = 0;
        while (i11 < size) {
            Enum r42 = (Enum) list.get(i11);
            Class<?> cls2 = r42.getClass();
            if (cls2 != this.f148896c) {
                jSONWriter2 = jSONWriter;
                jSONWriter.m10290l0(cls2).mo9791m(jSONWriter2, r42, null, this.f148896c, this.f148897d | j11);
            } else {
                jSONWriter2 = jSONWriter;
                jSONWriter2.mo10305p2(zM10313s0 ? r42.toString() : r42.name());
            }
            i11++;
            jSONWriter = jSONWriter2;
        }
        jSONWriter.mo10278h();
    }

    public C40924d5(Class cls, Class cls2, long j11) {
        this.f148895b = cls;
        this.f148896c = cls2;
        this.f148897d = j11;
    }
}
