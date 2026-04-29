package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.InterfaceC5474o;
import com.bumptech.glide.load.engine.InterfaceC5482s;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e;
import p058c4.C3114l;
import p058c4.C3116n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.resource.bitmap.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5517h implements InterfaceC5482s<Bitmap>, InterfaceC5474o {

    /* renamed from: a */
    public final Bitmap f16258a;

    /* renamed from: b */
    public final InterfaceC5447e f16259b;

    @Nullable
    /* renamed from: c */
    public static C5517h m18004c(@Nullable Bitmap bitmap, @NonNull InterfaceC5447e interfaceC5447e) {
        if (bitmap == null) {
            return null;
        }
        return new C5517h(bitmap, interfaceC5447e);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC5482s
    @NonNull
    /* renamed from: a */
    public Class<Bitmap> mo17880a() {
        return Bitmap.class;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC5482s
    @NonNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Bitmap get() {
        return this.f16258a;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC5482s
    public int getSize() {
        return C3116n.m5091h(this.f16258a);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC5474o
    public void initialize() {
        this.f16258a.prepareToDraw();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC5482s
    public void recycle() {
        this.f16259b.mo17715d(this.f16258a);
    }

    public C5517h(@NonNull Bitmap bitmap, @NonNull InterfaceC5447e interfaceC5447e) {
        this.f16258a = (Bitmap) C3114l.m5083e(bitmap, "Bitmap must not be null");
        this.f16259b = (InterfaceC5447e) C3114l.m5083e(interfaceC5447e, "BitmapPool must not be null");
    }
}
