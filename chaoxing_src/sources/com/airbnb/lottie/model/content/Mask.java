package com.airbnb.lottie.model.content;

import p500d0.C32332d;
import p500d0.C32336h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class Mask {

    /* renamed from: a */
    public final MaskMode f7054a;

    /* renamed from: b */
    public final C32336h f7055b;

    /* renamed from: c */
    public final C32332d f7056c;

    /* renamed from: d */
    public final boolean f7057d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum MaskMode {
        MASK_MODE_ADD,
        MASK_MODE_SUBTRACT,
        MASK_MODE_INTERSECT,
        MASK_MODE_NONE
    }

    /* renamed from: a */
    public MaskMode m9407a() {
        return this.f7054a;
    }

    /* renamed from: b */
    public C32336h m9408b() {
        return this.f7055b;
    }

    /* renamed from: c */
    public C32332d m9409c() {
        return this.f7056c;
    }

    /* renamed from: d */
    public boolean m9410d() {
        return this.f7057d;
    }

    public Mask(MaskMode maskMode, C32336h c32336h, C32332d c32332d, boolean z11) {
        this.f7054a = maskMode;
        this.f7055b = c32336h;
        this.f7056c = c32332d;
        this.f7057d = z11;
    }
}
