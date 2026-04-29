package p1035w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Type;
import p1035w1.C40939f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.y6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41094y6 extends C40939f3.a {

    /* renamed from: c */
    public static final C41094y6 f149234c = new C41094y6(false);

    /* renamed from: d */
    public static final C41094y6 f149235d = new C41094y6(true);

    /* renamed from: b */
    public final boolean f149236b;

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: c */
    public void mo9787c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        if (obj == null) {
            jSONWriter.mo10277g2();
            return;
        }
        String string = obj.toString();
        if (this.f149236b) {
            jSONWriter.mo10289k2(string);
        } else {
            jSONWriter.mo10305p2(string);
        }
    }

    public C41094y6(boolean z11) {
        this.f149236b = z11;
    }

    @Override // p1035w1.C40939f3.a, p1035w1.InterfaceC41010o2
    /* renamed from: H */
    public /* bridge */ /* synthetic */ void mo9781H(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        super.mo9781H(jSONWriter, obj, obj2, type, j11);
    }

    @Override // p1035w1.C40939f3.a, p1035w1.InterfaceC41010o2
    /* renamed from: z */
    public /* bridge */ /* synthetic */ void mo9795z(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        super.mo9795z(jSONWriter, obj, obj2, type, j11);
    }
}
