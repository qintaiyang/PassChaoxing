package p190e0;

import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.layer.AbstractC3160a;
import java.util.Arrays;
import java.util.List;
import p407z.C7843d;
import p407z.InterfaceC7842c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e0.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5788k implements InterfaceC5780c {

    /* renamed from: a */
    public final String f18107a;

    /* renamed from: b */
    public final List<InterfaceC5780c> f18108b;

    /* renamed from: c */
    public final boolean f18109c;

    @Override // p190e0.InterfaceC5780c
    /* renamed from: a */
    public InterfaceC7842c mo6122a(LottieDrawable lottieDrawable, AbstractC3160a abstractC3160a) {
        return new C7843d(lottieDrawable, abstractC3160a, this);
    }

    /* renamed from: b */
    public List<InterfaceC5780c> m19396b() {
        return this.f18108b;
    }

    /* renamed from: c */
    public String m19397c() {
        return this.f18107a;
    }

    /* renamed from: d */
    public boolean m19398d() {
        return this.f18109c;
    }

    public String toString() {
        return "ShapeGroup{name='" + this.f18107a + "' Shapes: " + Arrays.toString(this.f18108b.toArray()) + '}';
    }

    public C5788k(String str, List<InterfaceC5780c> list, boolean z9) {
        this.f18107a = str;
        this.f18108b = list;
        this.f18109c = z9;
    }
}
