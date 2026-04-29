package p531e0;

import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.layer.AbstractC3685a;
import java.util.Arrays;
import java.util.List;
import p1140z.C41799d;
import p1140z.InterfaceC41798c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e0.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C32680k implements InterfaceC32672c {

    /* renamed from: a */
    public final String f126194a;

    /* renamed from: b */
    public final List<InterfaceC32672c> f126195b;

    /* renamed from: c */
    public final boolean f126196c;

    @Override // p531e0.InterfaceC32672c
    /* renamed from: a */
    public InterfaceC41798c mo9411a(LottieDrawable lottieDrawable, AbstractC3685a abstractC3685a) {
        return new C41799d(lottieDrawable, abstractC3685a, this);
    }

    /* renamed from: b */
    public List<InterfaceC32672c> m132878b() {
        return this.f126195b;
    }

    /* renamed from: c */
    public String m132879c() {
        return this.f126194a;
    }

    /* renamed from: d */
    public boolean m132880d() {
        return this.f126196c;
    }

    public String toString() {
        return "ShapeGroup{name='" + this.f126194a + "' Shapes: " + Arrays.toString(this.f126195b.toArray()) + '}';
    }

    public C32680k(String str, List<InterfaceC32672c> list, boolean z11) {
        this.f126194a = str;
        this.f126195b = list;
        this.f126196c = z11;
    }
}
