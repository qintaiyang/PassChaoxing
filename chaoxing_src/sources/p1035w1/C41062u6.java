package p1035w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Type;
import java.util.OptionalLong;
import p1035w1.C40939f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.u6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C41062u6 extends C40939f3.a {

    /* renamed from: b */
    public static final C41062u6 f149200b = new C41062u6();

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: c */
    public void mo9787c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        if (obj == null) {
            jSONWriter.mo10277g2();
            return;
        }
        OptionalLong optionalLongM166142a = C41038r6.m166142a(obj);
        if (optionalLongM166142a.isPresent()) {
            jSONWriter.mo10246Q1(optionalLongM166142a.getAsLong());
        } else {
            jSONWriter.mo10277g2();
        }
    }

    @Override // p1035w1.C40939f3.a, p1035w1.InterfaceC41010o2
    /* renamed from: m */
    public void mo9791m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        if (obj == null) {
            jSONWriter.mo10277g2();
            return;
        }
        OptionalLong optionalLongM166142a = C41038r6.m166142a(obj);
        if (optionalLongM166142a.isPresent()) {
            jSONWriter.mo10246Q1(optionalLongM166142a.getAsLong());
        } else {
            jSONWriter.mo10277g2();
        }
    }
}
