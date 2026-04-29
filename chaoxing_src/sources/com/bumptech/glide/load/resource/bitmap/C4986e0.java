package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.ComponentCallbacks2C4877c;
import com.bumptech.glide.load.engine.InterfaceC4948o;
import com.bumptech.glide.load.engine.InterfaceC4956s;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4921e;
import p028c4.C2669l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.resource.bitmap.e0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4986e0 implements InterfaceC4956s<BitmapDrawable>, InterfaceC4948o {

    /* renamed from: a */
    public final Resources f14523a;

    /* renamed from: b */
    public final InterfaceC4956s<Bitmap> f14524b;

    @Nullable
    /* renamed from: c */
    public static InterfaceC4956s<BitmapDrawable> m14722c(@NonNull Resources resources, @Nullable InterfaceC4956s<Bitmap> interfaceC4956s) {
        if (interfaceC4956s == null) {
            return null;
        }
        return new C4986e0(resources, interfaceC4956s);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC4956s
    @NonNull
    /* renamed from: a */
    public Class<BitmapDrawable> mo14610a() {
        return BitmapDrawable.class;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC4956s
    @NonNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public BitmapDrawable get() {
        return new BitmapDrawable(this.f14523a, this.f14524b.get());
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC4956s
    public int getSize() {
        return this.f14524b.getSize();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC4948o
    public void initialize() {
        InterfaceC4956s<Bitmap> interfaceC4956s = this.f14524b;
        if (interfaceC4956s instanceof InterfaceC4948o) {
            ((InterfaceC4948o) interfaceC4956s).initialize();
        }
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC4956s
    public void recycle() {
        this.f14524b.recycle();
    }

    public C4986e0(@NonNull Resources resources, @NonNull InterfaceC4956s<Bitmap> interfaceC4956s) {
        this.f14523a = (Resources) C2669l.m2151d(resources);
        this.f14524b = (InterfaceC4956s) C2669l.m2151d(interfaceC4956s);
    }

    @Deprecated
    /* renamed from: d */
    public static C4986e0 m14723d(Context context, Bitmap bitmap) {
        return (C4986e0) m14722c(context.getResources(), C4991h.m14734c(bitmap, ComponentCallbacks2C4877c.m14090e(context).m14106h()));
    }

    @Deprecated
    /* renamed from: e */
    public static C4986e0 m14724e(Resources resources, InterfaceC4921e interfaceC4921e, Bitmap bitmap) {
        return (C4986e0) m14722c(resources, C4991h.m14734c(bitmap, interfaceC4921e));
    }
}
