package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4922f implements InterfaceC4921e {
    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4921e
    /* renamed from: e */
    public long mo14446e() {
        return 0L;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4921e
    /* renamed from: d */
    public void mo14445d(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4921e
    @NonNull
    /* renamed from: f */
    public Bitmap mo14447f(int i9, int i10, Bitmap.Config config) {
        return Bitmap.createBitmap(i9, i10, config);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4921e
    @NonNull
    /* renamed from: g */
    public Bitmap mo14448g(int i9, int i10, Bitmap.Config config) {
        return mo14447f(i9, i10, config);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4921e
    /* renamed from: b */
    public void mo14443b() {
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4921e
    /* renamed from: a */
    public void mo14442a(int i9) {
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4921e
    /* renamed from: c */
    public void mo14444c(float f10) {
    }
}
