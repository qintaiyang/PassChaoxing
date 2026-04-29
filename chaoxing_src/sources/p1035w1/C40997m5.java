package p1035w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Type;
import java.util.Map;
import p1035w1.C40939f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.m5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C40997m5 extends C40939f3.a {

    /* renamed from: b */
    public static final C40997m5 f149067b = new C40997m5();

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: c */
    public void mo9787c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        Map.Entry entry = (Map.Entry) obj;
        if (entry == null) {
            jSONWriter.mo10277g2();
            return;
        }
        jSONWriter.mo10276g1();
        jSONWriter.mo10291l1(entry.getKey());
        jSONWriter.mo10324v1();
        jSONWriter.mo10291l1(entry.getValue());
        jSONWriter.mo10281i();
    }

    @Override // p1035w1.C40939f3.a, p1035w1.InterfaceC41010o2
    /* renamed from: m */
    public void mo9791m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        Map.Entry entry = (Map.Entry) obj;
        if (entry == null) {
            jSONWriter.mo10277g2();
            return;
        }
        jSONWriter.mo10270e1(2);
        jSONWriter.mo10291l1(entry.getKey());
        jSONWriter.mo10291l1(entry.getValue());
    }
}
