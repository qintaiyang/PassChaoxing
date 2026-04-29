package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.load.engine.InterfaceC5474o;
import com.bumptech.glide.load.engine.InterfaceC5482s;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e;
import p058c4.C3114l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.resource.bitmap.e0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5512e0 implements InterfaceC5482s<BitmapDrawable>, InterfaceC5474o {

    /* renamed from: a */
    public final Resources f16250a;

    /* renamed from: b */
    public final InterfaceC5482s<Bitmap> f16251b;

    @Nullable
    /* renamed from: c */
    public static InterfaceC5482s<BitmapDrawable> m17992c(@NonNull Resources resources, @Nullable InterfaceC5482s<Bitmap> interfaceC5482s) {
        if (interfaceC5482s == null) {
            return null;
        }
        return new C5512e0(resources, interfaceC5482s);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC5482s
    @NonNull
    /* renamed from: a */
    public Class<BitmapDrawable> mo17880a() {
        return BitmapDrawable.class;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC5482s
    @NonNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public BitmapDrawable get() {
        return new BitmapDrawable(this.f16250a, this.f16251b.get());
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC5482s
    public int getSize() {
        return this.f16251b.getSize();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC5474o
    public void initialize() {
        InterfaceC5482s<Bitmap> interfaceC5482s = this.f16251b;
        if (interfaceC5482s instanceof InterfaceC5474o) {
            ((InterfaceC5474o) interfaceC5482s).initialize();
        }
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC5482s
    public void recycle() {
        this.f16251b.recycle();
    }

    public C5512e0(@NonNull Resources resources, @NonNull InterfaceC5482s<Bitmap> interfaceC5482s) {
        this.f16250a = (Resources) C3114l.m5082d(resources);
        this.f16251b = (InterfaceC5482s) C3114l.m5082d(interfaceC5482s);
    }

    @Deprecated
    /* renamed from: d */
    public static C5512e0 m17993d(Context context, Bitmap bitmap) {
        return (C5512e0) m17992c(context.getResources(), C5517h.m18004c(bitmap, ComponentCallbacks2C5403c.m17360e(context).m17376h()));
    }

    @Deprecated
    /* renamed from: e */
    public static C5512e0 m17994e(Resources resources, InterfaceC5447e interfaceC5447e, Bitmap bitmap) {
        return (C5512e0) m17992c(resources, C5517h.m18004c(bitmap, interfaceC5447e));
    }
}
