package com.airbnb.lottie.model.content;

import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.layer.AbstractC3685a;
import p1140z.C41817v;
import p1140z.InterfaceC41798c;
import p500d0.C32330b;
import p531e0.InterfaceC32672c;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ShapeTrimPath implements InterfaceC32672c {

    /* renamed from: a */
    public final String f7084a;

    /* renamed from: b */
    public final Type f7085b;

    /* renamed from: c */
    public final C32330b f7086c;

    /* renamed from: d */
    public final C32330b f7087d;

    /* renamed from: e */
    public final C32330b f7088e;

    /* renamed from: f */
    public final boolean f7089f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Type {
        SIMULTANEOUSLY,
        INDIVIDUALLY;

        public static Type forId(int i11) {
            if (i11 == 1) {
                return SIMULTANEOUSLY;
            }
            if (i11 == 2) {
                return INDIVIDUALLY;
            }
            throw new IllegalArgumentException("Unknown trim path type " + i11);
        }
    }

    @Override // p531e0.InterfaceC32672c
    /* renamed from: a */
    public InterfaceC41798c mo9411a(LottieDrawable lottieDrawable, AbstractC3685a abstractC3685a) {
        return new C41817v(abstractC3685a, this);
    }

    /* renamed from: b */
    public C32330b m9436b() {
        return this.f7087d;
    }

    /* renamed from: c */
    public String m9437c() {
        return this.f7084a;
    }

    /* renamed from: d */
    public C32330b m9438d() {
        return this.f7088e;
    }

    /* renamed from: e */
    public C32330b m9439e() {
        return this.f7086c;
    }

    /* renamed from: f */
    public Type m9440f() {
        return this.f7085b;
    }

    /* renamed from: g */
    public boolean m9441g() {
        return this.f7089f;
    }

    public String toString() {
        return "Trim Path: {start: " + this.f7086c + ", end: " + this.f7087d + ", offset: " + this.f7088e + C37850f.f139769d;
    }

    public ShapeTrimPath(String str, Type type, C32330b c32330b, C32330b c32330b2, C32330b c32330b3, boolean z11) {
        this.f7084a = str;
        this.f7085b = type;
        this.f7086c = c32330b;
        this.f7087d = c32330b2;
        this.f7088e = c32330b3;
        this.f7089f = z11;
    }
}
