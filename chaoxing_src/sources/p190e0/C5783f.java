package p190e0;

import android.graphics.PointF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.layer.AbstractC3160a;
import p178d0.C5656b;
import p178d0.InterfaceC5667m;
import p407z.C7855p;
import p407z.InterfaceC7842c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e0.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5783f implements InterfaceC5780c {

    /* renamed from: a */
    public final String f18086a;

    /* renamed from: b */
    public final InterfaceC5667m<PointF, PointF> f18087b;

    /* renamed from: c */
    public final InterfaceC5667m<PointF, PointF> f18088c;

    /* renamed from: d */
    public final C5656b f18089d;

    /* renamed from: e */
    public final boolean f18090e;

    @Override // p190e0.InterfaceC5780c
    /* renamed from: a */
    public InterfaceC7842c mo6122a(LottieDrawable lottieDrawable, AbstractC3160a abstractC3160a) {
        return new C7855p(lottieDrawable, abstractC3160a, this);
    }

    /* renamed from: b */
    public C5656b m19373b() {
        return this.f18089d;
    }

    /* renamed from: c */
    public String m19374c() {
        return this.f18086a;
    }

    /* renamed from: d */
    public InterfaceC5667m<PointF, PointF> m19375d() {
        return this.f18087b;
    }

    /* renamed from: e */
    public InterfaceC5667m<PointF, PointF> m19376e() {
        return this.f18088c;
    }

    /* renamed from: f */
    public boolean m19377f() {
        return this.f18090e;
    }

    public String toString() {
        return "RectangleShape{position=" + this.f18087b + ", size=" + this.f18088c + '}';
    }

    public C5783f(String str, InterfaceC5667m<PointF, PointF> interfaceC5667m, InterfaceC5667m<PointF, PointF> interfaceC5667m2, C5656b c5656b, boolean z9) {
        this.f18086a = str;
        this.f18087b = interfaceC5667m;
        this.f18088c = interfaceC5667m2;
        this.f18089d = c5656b;
        this.f18090e = z9;
    }
}
