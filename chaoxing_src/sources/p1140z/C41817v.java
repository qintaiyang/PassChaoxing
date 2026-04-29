package p1140z;

import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.AbstractC3685a;
import java.util.ArrayList;
import java.util.List;
import p001a0.AbstractC0000a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41817v implements InterfaceC41798c, AbstractC0000a.b {

    /* renamed from: a */
    public final String f151739a;

    /* renamed from: b */
    public final boolean f151740b;

    /* renamed from: c */
    public final List<AbstractC0000a.b> f151741c = new ArrayList();

    /* renamed from: d */
    public final ShapeTrimPath.Type f151742d;

    /* renamed from: e */
    public final AbstractC0000a<?, Float> f151743e;

    /* renamed from: f */
    public final AbstractC0000a<?, Float> f151744f;

    /* renamed from: g */
    public final AbstractC0000a<?, Float> f151745g;

    @Override // p001a0.AbstractC0000a.b
    /* renamed from: e */
    public void mo31e() {
        for (int i11 = 0; i11 < this.f151741c.size(); i11++) {
            this.f151741c.get(i11).mo31e();
        }
    }

    /* renamed from: b */
    public void m169099b(AbstractC0000a.b bVar) {
        this.f151741c.add(bVar);
    }

    /* renamed from: d */
    public AbstractC0000a<?, Float> m169100d() {
        return this.f151744f;
    }

    /* renamed from: g */
    public AbstractC0000a<?, Float> m169101g() {
        return this.f151745g;
    }

    @Override // p1140z.InterfaceC41798c
    public String getName() {
        return this.f151739a;
    }

    /* renamed from: i */
    public AbstractC0000a<?, Float> m169102i() {
        return this.f151743e;
    }

    /* renamed from: j */
    public ShapeTrimPath.Type m169103j() {
        return this.f151742d;
    }

    /* renamed from: k */
    public boolean m169104k() {
        return this.f151740b;
    }

    public C41817v(AbstractC3685a abstractC3685a, ShapeTrimPath shapeTrimPath) {
        this.f151739a = shapeTrimPath.m9437c();
        this.f151740b = shapeTrimPath.m9441g();
        this.f151742d = shapeTrimPath.m9440f();
        AbstractC0000a<Float, Float> abstractC0000aMo131785a = shapeTrimPath.m9439e().mo131785a();
        this.f151743e = abstractC0000aMo131785a;
        AbstractC0000a<Float, Float> abstractC0000aMo131785a2 = shapeTrimPath.m9436b().mo131785a();
        this.f151744f = abstractC0000aMo131785a2;
        AbstractC0000a<Float, Float> abstractC0000aMo131785a3 = shapeTrimPath.m9438d().mo131785a();
        this.f151745g = abstractC0000aMo131785a3;
        abstractC3685a.m9498i(abstractC0000aMo131785a);
        abstractC3685a.m9498i(abstractC0000aMo131785a2);
        abstractC3685a.m9498i(abstractC0000aMo131785a3);
        abstractC0000aMo131785a.m17a(this);
        abstractC0000aMo131785a2.m17a(this);
        abstractC0000aMo131785a3.m17a(this);
    }

    @Override // p1140z.InterfaceC41798c
    /* renamed from: f */
    public void mo9497f(List<InterfaceC41798c> list, List<InterfaceC41798c> list2) {
    }
}
