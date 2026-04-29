package com.bumptech.glide.load.engine.bitmap_recycle;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4925i implements InterfaceC4917a<int[]> {

    /* renamed from: a */
    public static final String f14168a = "IntegerArrayPool";

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4917a
    /* renamed from: b */
    public int mo14422b() {
        return 4;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4917a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public int mo14421a(int[] iArr) {
        return iArr.length;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4917a
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public int[] newArray(int i9) {
        return new int[i9];
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4917a
    public String getTag() {
        return f14168a;
    }
}
