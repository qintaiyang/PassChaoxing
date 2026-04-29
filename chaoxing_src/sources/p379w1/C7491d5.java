package p379w1;

import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C3745s0;
import java.lang.reflect.Type;
import java.util.List;
import p379w1.C7506f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.d5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7491d5 extends C7506f3.a {

    /* renamed from: b */
    public final Class f23238b;

    /* renamed from: c */
    public final Class f23239c;

    /* renamed from: d */
    public final long f23240d;

    /* renamed from: e */
    public byte[] f23241e;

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

    @Override // p379w1.C7506f3.a, p379w1.InterfaceC7577o2
    /* renamed from: m */
    public void mo6503m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        JSONWriter jSONWriter2;
        if (obj == null) {
            jSONWriter.mo6995g2();
            return;
        }
        Class<?> cls = obj.getClass();
        if (jSONWriter.m6946E0(obj) && this.f23238b != cls) {
            jSONWriter.mo7043v2(C3745s0.m7914l(cls));
        }
        List list = (List) obj;
        int size = list.size();
        jSONWriter.mo6988e1(size);
        boolean zM7031s0 = jSONWriter.m7031s0(JSONWriter.Feature.WriteEnumUsingToString);
        int i9 = 0;
        while (i9 < size) {
            Enum r42 = (Enum) list.get(i9);
            Class<?> cls2 = r42.getClass();
            if (cls2 != this.f23239c) {
                jSONWriter2 = jSONWriter;
                jSONWriter.m7008l0(cls2).mo6503m(jSONWriter2, r42, null, this.f23239c, this.f23240d | j9);
            } else {
                jSONWriter2 = jSONWriter;
                jSONWriter2.mo7023p2(zM7031s0 ? r42.toString() : r42.name());
            }
            i9++;
            jSONWriter = jSONWriter2;
        }
        jSONWriter.mo6996h();
    }

    public C7491d5(Class cls, Class cls2, long j9) {
        this.f23238b = cls;
        this.f23239c = cls2;
        this.f23240d = j9;
    }
}
