package p379w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Type;
import p379w1.C7506f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.y6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7661y6 extends C7506f3.a {

    /* renamed from: c */
    public static final C7661y6 f23577c = new C7661y6(false);

    /* renamed from: d */
    public static final C7661y6 f23578d = new C7661y6(true);

    /* renamed from: b */
    public final boolean f23579b;

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: c */
    public void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        if (obj == null) {
            jSONWriter.mo6995g2();
            return;
        }
        String string = obj.toString();
        if (this.f23579b) {
            jSONWriter.mo7007k2(string);
        } else {
            jSONWriter.mo7023p2(string);
        }
    }

    public C7661y6(boolean z9) {
        this.f23579b = z9;
    }

    @Override // p379w1.C7506f3.a, p379w1.InterfaceC7577o2
    /* renamed from: H */
    public /* bridge */ /* synthetic */ void mo6493H(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        super.mo6493H(jSONWriter, obj, obj2, type, j9);
    }

    @Override // p379w1.C7506f3.a, p379w1.InterfaceC7577o2
    /* renamed from: z */
    public /* bridge */ /* synthetic */ void mo6507z(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        super.mo6507z(jSONWriter, obj, obj2, type, j9);
    }
}
