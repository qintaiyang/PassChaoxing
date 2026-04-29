package p190e0;

import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.layer.AbstractC3160a;
import p178d0.C5662h;
import p407z.C7858s;
import p407z.InterfaceC7842c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e0.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5789l implements InterfaceC5780c {

    /* renamed from: a */
    public final String f18110a;

    /* renamed from: b */
    public final int f18111b;

    /* renamed from: c */
    public final C5662h f18112c;

    /* renamed from: d */
    public final boolean f18113d;

    @Override // p190e0.InterfaceC5780c
    /* renamed from: a */
    public InterfaceC7842c mo6122a(LottieDrawable lottieDrawable, AbstractC3160a abstractC3160a) {
        return new C7858s(lottieDrawable, abstractC3160a, this);
    }

    /* renamed from: b */
    public String m19399b() {
        return this.f18110a;
    }

    /* renamed from: c */
    public C5662h m19400c() {
        return this.f18112c;
    }

    /* renamed from: d */
    public boolean m19401d() {
        return this.f18113d;
    }

    public String toString() {
        return "ShapePath{name=" + this.f18110a + ", index=" + this.f18111b + '}';
    }

    public C5789l(String str, int i9, C5662h c5662h, boolean z9) {
        this.f18110a = str;
        this.f18111b = i9;
        this.f18112c = c5662h;
        this.f18113d = z9;
    }
}
