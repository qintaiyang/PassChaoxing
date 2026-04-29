package p190e0;

import android.graphics.PointF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.layer.AbstractC3160a;
import p178d0.C5660f;
import p178d0.InterfaceC5667m;
import p407z.C7845f;
import p407z.InterfaceC7842c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e0.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5779b implements InterfaceC5780c {

    /* renamed from: a */
    public final String f18069a;

    /* renamed from: b */
    public final InterfaceC5667m<PointF, PointF> f18070b;

    /* renamed from: c */
    public final C5660f f18071c;

    /* renamed from: d */
    public final boolean f18072d;

    /* renamed from: e */
    public final boolean f18073e;

    @Override // p190e0.InterfaceC5780c
    /* renamed from: a */
    public InterfaceC7842c mo6122a(LottieDrawable lottieDrawable, AbstractC3160a abstractC3160a) {
        return new C7845f(lottieDrawable, abstractC3160a, this);
    }

    /* renamed from: b */
    public String m19356b() {
        return this.f18069a;
    }

    /* renamed from: c */
    public InterfaceC5667m<PointF, PointF> m19357c() {
        return this.f18070b;
    }

    /* renamed from: d */
    public C5660f m19358d() {
        return this.f18071c;
    }

    /* renamed from: e */
    public boolean m19359e() {
        return this.f18073e;
    }

    /* renamed from: f */
    public boolean m19360f() {
        return this.f18072d;
    }

    public C5779b(String str, InterfaceC5667m<PointF, PointF> interfaceC5667m, C5660f c5660f, boolean z9, boolean z10) {
        this.f18069a = str;
        this.f18070b = interfaceC5667m;
        this.f18071c = c5660f;
        this.f18072d = z9;
        this.f18073e = z10;
    }
}
