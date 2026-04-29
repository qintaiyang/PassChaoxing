package com.bumptech.glide.load.resource.bitmap;

import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.InterfaceC4948o;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4921e;
import p028c4.C2671n;
import p351t3.AbstractC7249i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.resource.bitmap.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4981c extends AbstractC7249i<BitmapDrawable> implements InterfaceC4948o {

    /* renamed from: b */
    public final InterfaceC4921e f14501b;

    @Override // com.bumptech.glide.load.engine.InterfaceC4956s
    @NonNull
    /* renamed from: a */
    public Class<BitmapDrawable> mo14610a() {
        return BitmapDrawable.class;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC4956s
    public int getSize() {
        return C2671n.m2160h(((BitmapDrawable) this.f22702a).getBitmap());
    }

    @Override // p351t3.AbstractC7249i, com.bumptech.glide.load.engine.InterfaceC4948o
    public void initialize() {
        ((BitmapDrawable) this.f22702a).getBitmap().prepareToDraw();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC4956s
    public void recycle() {
        this.f14501b.mo14445d(((BitmapDrawable) this.f22702a).getBitmap());
    }

    public C4981c(BitmapDrawable bitmapDrawable, InterfaceC4921e interfaceC4921e) {
        super(bitmapDrawable);
        this.f14501b = interfaceC4921e;
    }
}
