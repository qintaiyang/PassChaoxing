package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5448f implements InterfaceC5447e {
    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e
    /* renamed from: e */
    public long mo17716e() {
        return 0L;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e
    /* renamed from: d */
    public void mo17715d(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e
    @NonNull
    /* renamed from: f */
    public Bitmap mo17717f(int i11, int i12, Bitmap.Config config) {
        return Bitmap.createBitmap(i11, i12, config);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e
    @NonNull
    /* renamed from: g */
    public Bitmap mo17718g(int i11, int i12, Bitmap.Config config) {
        return mo17717f(i11, i12, config);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e
    /* renamed from: b */
    public void mo17713b() {
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e
    /* renamed from: a */
    public void mo17712a(int i11) {
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e
    /* renamed from: c */
    public void mo17714c(float f11) {
    }
}
