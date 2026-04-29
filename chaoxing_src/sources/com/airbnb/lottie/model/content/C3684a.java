package com.airbnb.lottie.model.content;

import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.ShapeStroke;
import com.airbnb.lottie.model.layer.AbstractC3685a;
import java.util.List;
import p1140z.C41804i;
import p1140z.InterfaceC41798c;
import p500d0.C32330b;
import p500d0.C32331c;
import p500d0.C32332d;
import p500d0.C32334f;
import p531e0.InterfaceC32672c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.airbnb.lottie.model.content.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3684a implements InterfaceC32672c {

    /* renamed from: a */
    public final String f7090a;

    /* renamed from: b */
    public final GradientType f7091b;

    /* renamed from: c */
    public final C32331c f7092c;

    /* renamed from: d */
    public final C32332d f7093d;

    /* renamed from: e */
    public final C32334f f7094e;

    /* renamed from: f */
    public final C32334f f7095f;

    /* renamed from: g */
    public final C32330b f7096g;

    /* renamed from: h */
    public final ShapeStroke.LineCapType f7097h;

    /* renamed from: i */
    public final ShapeStroke.LineJoinType f7098i;

    /* renamed from: j */
    public final float f7099j;

    /* renamed from: k */
    public final List<C32330b> f7100k;

    /* renamed from: l */
    @Nullable
    public final C32330b f7101l;

    /* renamed from: m */
    public final boolean f7102m;

    @Override // p531e0.InterfaceC32672c
    /* renamed from: a */
    public InterfaceC41798c mo9411a(LottieDrawable lottieDrawable, AbstractC3685a abstractC3685a) {
        return new C41804i(lottieDrawable, abstractC3685a, this);
    }

    /* renamed from: b */
    public ShapeStroke.LineCapType m9442b() {
        return this.f7097h;
    }

    @Nullable
    /* renamed from: c */
    public C32330b m9443c() {
        return this.f7101l;
    }

    /* renamed from: d */
    public C32334f m9444d() {
        return this.f7095f;
    }

    /* renamed from: e */
    public C32331c m9445e() {
        return this.f7092c;
    }

    /* renamed from: f */
    public GradientType m9446f() {
        return this.f7091b;
    }

    /* renamed from: g */
    public ShapeStroke.LineJoinType m9447g() {
        return this.f7098i;
    }

    /* renamed from: h */
    public List<C32330b> m9448h() {
        return this.f7100k;
    }

    /* renamed from: i */
    public float m9449i() {
        return this.f7099j;
    }

    /* renamed from: j */
    public String m9450j() {
        return this.f7090a;
    }

    /* renamed from: k */
    public C32332d m9451k() {
        return this.f7093d;
    }

    /* renamed from: l */
    public C32334f m9452l() {
        return this.f7094e;
    }

    /* renamed from: m */
    public C32330b m9453m() {
        return this.f7096g;
    }

    /* renamed from: n */
    public boolean m9454n() {
        return this.f7102m;
    }

    public C3684a(String str, GradientType gradientType, C32331c c32331c, C32332d c32332d, C32334f c32334f, C32334f c32334f2, C32330b c32330b, ShapeStroke.LineCapType lineCapType, ShapeStroke.LineJoinType lineJoinType, float f11, List<C32330b> list, @Nullable C32330b c32330b2, boolean z11) {
        this.f7090a = str;
        this.f7091b = gradientType;
        this.f7092c = c32331c;
        this.f7093d = c32332d;
        this.f7094e = c32334f;
        this.f7095f = c32334f2;
        this.f7096g = c32330b;
        this.f7097h = lineCapType;
        this.f7098i = lineJoinType;
        this.f7099j = f11;
        this.f7100k = list;
        this.f7101l = c32330b2;
        this.f7102m = z11;
    }
}
