package p407z;

import a0.a;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.AbstractC3160a;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7861v implements InterfaceC7842c, a.b {

    /* renamed from: a */
    public final String f24479a;

    /* renamed from: b */
    public final boolean f24480b;

    /* renamed from: c */
    public final List<a.b> f24481c = new ArrayList();

    /* renamed from: d */
    public final ShapeTrimPath.Type f24482d;

    /* renamed from: e */
    public final a<?, Float> f24483e;

    /* renamed from: f */
    public final a<?, Float> f24484f;

    /* renamed from: g */
    public final a<?, Float> f24485g;

    /* renamed from: e */
    public void m25929e() {
        for (int i9 = 0; i9 < this.f24481c.size(); i9++) {
            this.f24481c.get(i9).e();
        }
    }

    /* renamed from: b */
    public void m25927b(a.b bVar) {
        this.f24481c.add(bVar);
    }

    /* renamed from: d */
    public a<?, Float> m25928d() {
        return this.f24484f;
    }

    /* renamed from: g */
    public a<?, Float> m25930g() {
        return this.f24485g;
    }

    @Override // p407z.InterfaceC7842c
    public String getName() {
        return this.f24479a;
    }

    /* renamed from: i */
    public a<?, Float> m25931i() {
        return this.f24483e;
    }

    /* renamed from: j */
    public ShapeTrimPath.Type m25932j() {
        return this.f24482d;
    }

    /* renamed from: k */
    public boolean m25933k() {
        return this.f24480b;
    }

    public C7861v(AbstractC3160a abstractC3160a, ShapeTrimPath shapeTrimPath) {
        this.f24479a = shapeTrimPath.m6148c();
        this.f24480b = shapeTrimPath.m6152g();
        this.f24482d = shapeTrimPath.m6151f();
        a<Float, Float> aVarMo19064a = shapeTrimPath.m6150e().mo19064a();
        this.f24483e = aVarMo19064a;
        a<Float, Float> aVarMo19064a2 = shapeTrimPath.m6147b().mo19064a();
        this.f24484f = aVarMo19064a2;
        a<Float, Float> aVarMo19064a3 = shapeTrimPath.m6149d().mo19064a();
        this.f24485g = aVarMo19064a3;
        abstractC3160a.m6210i(aVarMo19064a);
        abstractC3160a.m6210i(aVarMo19064a2);
        abstractC3160a.m6210i(aVarMo19064a3);
        aVarMo19064a.a(this);
        aVarMo19064a2.a(this);
        aVarMo19064a3.a(this);
    }

    @Override // p407z.InterfaceC7842c
    /* renamed from: f */
    public void mo6209f(List<InterfaceC7842c> list, List<InterfaceC7842c> list2) {
    }
}
