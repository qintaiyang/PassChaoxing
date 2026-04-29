package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.InterfaceC4948o;
import com.bumptech.glide.load.engine.InterfaceC4956s;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4921e;
import p028c4.C2669l;
import p028c4.C2671n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.resource.bitmap.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4991h implements InterfaceC4956s<Bitmap>, InterfaceC4948o {

    /* renamed from: a */
    public final Bitmap f14531a;

    /* renamed from: b */
    public final InterfaceC4921e f14532b;

    @Nullable
    /* renamed from: c */
    public static C4991h m14734c(@Nullable Bitmap bitmap, @NonNull InterfaceC4921e interfaceC4921e) {
        if (bitmap == null) {
            return null;
        }
        return new C4991h(bitmap, interfaceC4921e);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC4956s
    @NonNull
    /* renamed from: a */
    public Class<Bitmap> mo14610a() {
        return Bitmap.class;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC4956s
    @NonNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Bitmap get() {
        return this.f14531a;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC4956s
    public int getSize() {
        return C2671n.m2160h(this.f14531a);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC4948o
    public void initialize() {
        this.f14531a.prepareToDraw();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC4956s
    public void recycle() {
        this.f14532b.mo14445d(this.f14531a);
    }

    public C4991h(@NonNull Bitmap bitmap, @NonNull InterfaceC4921e interfaceC4921e) {
        this.f14531a = (Bitmap) C2669l.m2152e(bitmap, "Bitmap must not be null");
        this.f14532b = (InterfaceC4921e) C2669l.m2152e(interfaceC4921e, "BitmapPool must not be null");
    }
}
