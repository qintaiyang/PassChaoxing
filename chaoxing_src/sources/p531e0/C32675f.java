package p531e0;

import android.graphics.PointF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.layer.AbstractC3685a;
import p1140z.C41811p;
import p1140z.InterfaceC41798c;
import p500d0.C32330b;
import p500d0.InterfaceC32341m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e0.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C32675f implements InterfaceC32672c {

    /* renamed from: a */
    public final String f126173a;

    /* renamed from: b */
    public final InterfaceC32341m<PointF, PointF> f126174b;

    /* renamed from: c */
    public final InterfaceC32341m<PointF, PointF> f126175c;

    /* renamed from: d */
    public final C32330b f126176d;

    /* renamed from: e */
    public final boolean f126177e;

    @Override // p531e0.InterfaceC32672c
    /* renamed from: a */
    public InterfaceC41798c mo9411a(LottieDrawable lottieDrawable, AbstractC3685a abstractC3685a) {
        return new C41811p(lottieDrawable, abstractC3685a, this);
    }

    /* renamed from: b */
    public C32330b m132855b() {
        return this.f126176d;
    }

    /* renamed from: c */
    public String m132856c() {
        return this.f126173a;
    }

    /* renamed from: d */
    public InterfaceC32341m<PointF, PointF> m132857d() {
        return this.f126174b;
    }

    /* renamed from: e */
    public InterfaceC32341m<PointF, PointF> m132858e() {
        return this.f126175c;
    }

    /* renamed from: f */
    public boolean m132859f() {
        return this.f126177e;
    }

    public String toString() {
        return "RectangleShape{position=" + this.f126174b + ", size=" + this.f126175c + '}';
    }

    public C32675f(String str, InterfaceC32341m<PointF, PointF> interfaceC32341m, InterfaceC32341m<PointF, PointF> interfaceC32341m2, C32330b c32330b, boolean z11) {
        this.f126173a = str;
        this.f126174b = interfaceC32341m;
        this.f126175c = interfaceC32341m2;
        this.f126176d = c32330b;
        this.f126177e = z11;
    }
}
