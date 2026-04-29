package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.load.engine.InterfaceC5482s;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e;
import p058c4.C3116n;
import p758m3.InterfaceC37618h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.resource.bitmap.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC5519i implements InterfaceC37618h<Bitmap> {
    /* renamed from: c */
    public abstract Bitmap mo17964c(@NonNull InterfaceC5447e interfaceC5447e, @NonNull Bitmap bitmap, int i11, int i12);

    @Override // p758m3.InterfaceC37618h
    @NonNull
    /* renamed from: a */
    public final InterfaceC5482s<Bitmap> mo17987a(@NonNull Context context, @NonNull InterfaceC5482s<Bitmap> interfaceC5482s, int i11, int i12) {
        if (C3116n.m5106w(i11, i12)) {
            InterfaceC5447e interfaceC5447eM17376h = ComponentCallbacks2C5403c.m17360e(context).m17376h();
            Bitmap bitmap = interfaceC5482s.get();
            if (i11 == Integer.MIN_VALUE) {
                i11 = bitmap.getWidth();
            }
            if (i12 == Integer.MIN_VALUE) {
                i12 = bitmap.getHeight();
            }
            Bitmap bitmapMo17964c = mo17964c(interfaceC5447eM17376h, bitmap, i11, i12);
            if (bitmap.equals(bitmapMo17964c)) {
                return interfaceC5482s;
            }
            return C5517h.m18004c(bitmapMo17964c, interfaceC5447eM17376h);
        }
        throw new IllegalArgumentException("Cannot apply transformation on width: " + i11 + " or height: " + i12 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
    }
}
