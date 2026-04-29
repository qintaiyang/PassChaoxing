package com.bumptech.glide.load.resource.bitmap;

import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.InterfaceC5474o;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e;
import p058c4.C3116n;
import p955t3.AbstractC40151i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.resource.bitmap.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5507c extends AbstractC40151i<BitmapDrawable> implements InterfaceC5474o {

    /* renamed from: b */
    public final InterfaceC5447e f16228b;

    @Override // com.bumptech.glide.load.engine.InterfaceC5482s
    @NonNull
    /* renamed from: a */
    public Class<BitmapDrawable> mo17880a() {
        return BitmapDrawable.class;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC5482s
    public int getSize() {
        return C3116n.m5091h(((BitmapDrawable) this.f146355a).getBitmap());
    }

    @Override // p955t3.AbstractC40151i, com.bumptech.glide.load.engine.InterfaceC5474o
    public void initialize() {
        ((BitmapDrawable) this.f146355a).getBitmap().prepareToDraw();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC5482s
    public void recycle() {
        this.f16228b.mo17715d(((BitmapDrawable) this.f146355a).getBitmap());
    }

    public C5507c(BitmapDrawable bitmapDrawable, InterfaceC5447e interfaceC5447e) {
        super(bitmapDrawable);
        this.f16228b = interfaceC5447e;
    }
}
