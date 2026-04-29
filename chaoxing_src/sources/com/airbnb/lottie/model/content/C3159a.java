package com.airbnb.lottie.model.content;

import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.ShapeStroke;
import com.airbnb.lottie.model.layer.AbstractC3160a;
import java.util.List;
import p178d0.C5656b;
import p178d0.C5657c;
import p178d0.C5658d;
import p178d0.C5660f;
import p190e0.InterfaceC5780c;
import p407z.C7848i;
import p407z.InterfaceC7842c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.airbnb.lottie.model.content.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3159a implements InterfaceC5780c {

    /* renamed from: a */
    public final String f5363a;

    /* renamed from: b */
    public final GradientType f5364b;

    /* renamed from: c */
    public final C5657c f5365c;

    /* renamed from: d */
    public final C5658d f5366d;

    /* renamed from: e */
    public final C5660f f5367e;

    /* renamed from: f */
    public final C5660f f5368f;

    /* renamed from: g */
    public final C5656b f5369g;

    /* renamed from: h */
    public final ShapeStroke.LineCapType f5370h;

    /* renamed from: i */
    public final ShapeStroke.LineJoinType f5371i;

    /* renamed from: j */
    public final float f5372j;

    /* renamed from: k */
    public final List<C5656b> f5373k;

    /* renamed from: l */
    @Nullable
    public final C5656b f5374l;

    /* renamed from: m */
    public final boolean f5375m;

    @Override // p190e0.InterfaceC5780c
    /* renamed from: a */
    public InterfaceC7842c mo6122a(LottieDrawable lottieDrawable, AbstractC3160a abstractC3160a) {
        return new C7848i(lottieDrawable, abstractC3160a, this);
    }

    /* renamed from: b */
    public ShapeStroke.LineCapType m6153b() {
        return this.f5370h;
    }

    @Nullable
    /* renamed from: c */
    public C5656b m6154c() {
        return this.f5374l;
    }

    /* renamed from: d */
    public C5660f m6155d() {
        return this.f5368f;
    }

    /* renamed from: e */
    public C5657c m6156e() {
        return this.f5365c;
    }

    /* renamed from: f */
    public GradientType m6157f() {
        return this.f5364b;
    }

    /* renamed from: g */
    public ShapeStroke.LineJoinType m6158g() {
        return this.f5371i;
    }

    /* renamed from: h */
    public List<C5656b> m6159h() {
        return this.f5373k;
    }

    /* renamed from: i */
    public float m6160i() {
        return this.f5372j;
    }

    /* renamed from: j */
    public String m6161j() {
        return this.f5363a;
    }

    /* renamed from: k */
    public C5658d m6162k() {
        return this.f5366d;
    }

    /* renamed from: l */
    public C5660f m6163l() {
        return this.f5367e;
    }

    /* renamed from: m */
    public C5656b m6164m() {
        return this.f5369g;
    }

    /* renamed from: n */
    public boolean m6165n() {
        return this.f5375m;
    }

    public C3159a(String str, GradientType gradientType, C5657c c5657c, C5658d c5658d, C5660f c5660f, C5660f c5660f2, C5656b c5656b, ShapeStroke.LineCapType lineCapType, ShapeStroke.LineJoinType lineJoinType, float f10, List<C5656b> list, @Nullable C5656b c5656b2, boolean z9) {
        this.f5363a = str;
        this.f5364b = gradientType;
        this.f5365c = c5657c;
        this.f5366d = c5658d;
        this.f5367e = c5660f;
        this.f5368f = c5660f2;
        this.f5369g = c5656b;
        this.f5370h = lineCapType;
        this.f5371i = lineJoinType;
        this.f5372j = f10;
        this.f5373k = list;
        this.f5374l = c5656b2;
        this.f5375m = z9;
    }
}
