package com.airbnb.lottie.model.content;

import android.graphics.PointF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.layer.AbstractC3685a;
import p1140z.C41810o;
import p1140z.InterfaceC41798c;
import p500d0.C32330b;
import p500d0.InterfaceC32341m;
import p531e0.InterfaceC32672c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class PolystarShape implements InterfaceC32672c {

    /* renamed from: a */
    public final String f7061a;

    /* renamed from: b */
    public final Type f7062b;

    /* renamed from: c */
    public final C32330b f7063c;

    /* renamed from: d */
    public final InterfaceC32341m<PointF, PointF> f7064d;

    /* renamed from: e */
    public final C32330b f7065e;

    /* renamed from: f */
    public final C32330b f7066f;

    /* renamed from: g */
    public final C32330b f7067g;

    /* renamed from: h */
    public final C32330b f7068h;

    /* renamed from: i */
    public final C32330b f7069i;

    /* renamed from: j */
    public final boolean f7070j;

    /* renamed from: k */
    public final boolean f7071k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Type {
        STAR(1),
        POLYGON(2);

        private final int value;

        Type(int i11) {
            this.value = i11;
        }

        public static Type forValue(int i11) {
            for (Type type : values()) {
                if (type.value == i11) {
                    return type;
                }
            }
            return null;
        }
    }

    @Override // p531e0.InterfaceC32672c
    /* renamed from: a */
    public InterfaceC41798c mo9411a(LottieDrawable lottieDrawable, AbstractC3685a abstractC3685a) {
        return new C41810o(lottieDrawable, abstractC3685a, this);
    }

    /* renamed from: b */
    public C32330b m9415b() {
        return this.f7066f;
    }

    /* renamed from: c */
    public C32330b m9416c() {
        return this.f7068h;
    }

    /* renamed from: d */
    public String m9417d() {
        return this.f7061a;
    }

    /* renamed from: e */
    public C32330b m9418e() {
        return this.f7067g;
    }

    /* renamed from: f */
    public C32330b m9419f() {
        return this.f7069i;
    }

    /* renamed from: g */
    public C32330b m9420g() {
        return this.f7063c;
    }

    /* renamed from: h */
    public InterfaceC32341m<PointF, PointF> m9421h() {
        return this.f7064d;
    }

    /* renamed from: i */
    public C32330b m9422i() {
        return this.f7065e;
    }

    /* renamed from: j */
    public Type m9423j() {
        return this.f7062b;
    }

    /* renamed from: k */
    public boolean m9424k() {
        return this.f7070j;
    }

    /* renamed from: l */
    public boolean m9425l() {
        return this.f7071k;
    }

    public PolystarShape(String str, Type type, C32330b c32330b, InterfaceC32341m<PointF, PointF> interfaceC32341m, C32330b c32330b2, C32330b c32330b3, C32330b c32330b4, C32330b c32330b5, C32330b c32330b6, boolean z11, boolean z12) {
        this.f7061a = str;
        this.f7062b = type;
        this.f7063c = c32330b;
        this.f7064d = interfaceC32341m;
        this.f7065e = c32330b2;
        this.f7066f = c32330b3;
        this.f7067g = c32330b4;
        this.f7068h = c32330b5;
        this.f7069i = c32330b6;
        this.f7070j = z11;
        this.f7071k = z12;
    }
}
