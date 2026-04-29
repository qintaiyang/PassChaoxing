package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.engine.InterfaceC5482s;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e;
import java.io.File;
import p758m3.C37615e;
import p758m3.InterfaceC37617g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.resource.bitmap.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5505b implements InterfaceC37617g<BitmapDrawable> {

    /* renamed from: a */
    public final InterfaceC5447e f16208a;

    /* renamed from: b */
    public final InterfaceC37617g<Bitmap> f16209b;

    @Override // p758m3.InterfaceC37617g
    @NonNull
    /* renamed from: b */
    public EncodeStrategy mo17966b(@NonNull C37615e c37615e) {
        return this.f16209b.mo17966b(c37615e);
    }

    @Override // p758m3.InterfaceC37611a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean mo17965a(@NonNull InterfaceC5482s<BitmapDrawable> interfaceC5482s, @NonNull File file, @NonNull C37615e c37615e) {
        return this.f16209b.mo17965a(new C5517h(interfaceC5482s.get().getBitmap(), this.f16208a), file, c37615e);
    }

    public C5505b(InterfaceC5447e interfaceC5447e, InterfaceC37617g<Bitmap> interfaceC37617g) {
        this.f16208a = interfaceC5447e;
        this.f16209b = interfaceC37617g;
    }
}
